package actors

import akka.actor.{Actor, ActorRef, ActorSystem, Props}

class PongActor extends Actor{
  def receive = {
    case "ping" =>
      println("PongActor received: ping")
      sender() ! "pong" // reply back to the sender
  }
}

// the PingActor
class PingActor(pongActor: ActorRef) extends Actor {
  var counter = 0

  def receive = {
    case "start" =>
      println("PingActor started the game!")
      pongActor ! "ping" // send the first ping

    case "pong" =>
      println("PingActor received: pong")
      counter += 1
      if (counter < 5) { // limit the number of exchanges
        pongActor ! "ping"
      } else {
        println("PingActor: game over.")
        context.system.terminate()
      }
  }
}
object PingPongApp extends App {
  val system = ActorSystem("PingPongSystem")
  val pong = system.actorOf(Props[PongActor](), "pongActor")
  val ping = system.actorOf(Props(new PingActor(pong)), "pingActor")
  
  ping ! "start"
}
