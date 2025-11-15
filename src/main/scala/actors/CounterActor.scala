package actors

import akka.actor.{Actor, ActorRef, ActorSystem, Props}
class CounterActor extends Actor{
  var counter = 0
  def receive = {
    case "inc" =>
      counter += 1
    case "dec" =>
      counter -= 1
    case "get" =>
      println(counter)

  }

}
object CounterActor extends App{
  val system = ActorSystem("CounterActorSystem")
  val counterRef = system.actorOf(Props[CounterActor](), "conterActor")

  counterRef ! "inc"
  counterRef ! "dec"
  counterRef ! "get"

  system.terminate()
  }
