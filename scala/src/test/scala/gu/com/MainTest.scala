package gu.com

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

import scala.collection.parallel.*
import scala.collection.parallel.CollectionConverters.seqIsParallelizable
import scala.collection.parallel.CollectionConverters.ArrayIsParallelizable


class MainTest extends AnyFlatSpec with Matchers {

  "the user" should "not be able to play if they have not joined" in {
    val initialFloat = 100
    val fruitMachine = FruitMachine(initialFloat)
    val exception = intercept[Exception](fruitMachine.play("NOT_JOINED"))
    assert(exception.getMessage.contains("NOT_JOINED has not joined! call join() first"))
  }

  "play" should "increase the machineFloat by the cost" in {
    val initialFloat = 100
    val fruitMachine = FruitMachine(initialFloat)
    val playCost = FruitMachine.PLAY_COST
    fruitMachine.join("user")
    fruitMachine.play("user")
    fruitMachine.machineFloat.shouldEqual(initialFloat+playCost)
  }

  "allDistinct" should "be true if all the slots are unique" in {
    val distinctValues: Array[Colour] = Array(Colour.Black, Colour.White, Colour.Green, Colour.Yellow)
    assert(FruitMachine.allDistinct(distinctValues))
  }

  "allDistinct" should "be false if all the slots are not unique" in {
    val nonDistinctValues: Array[Colour] = Array(Colour.Black, Colour.Black, Colour.Green, Colour.Yellow)
    assert(!FruitMachine.allDistinct(nonDistinctValues))
  }

  "allTheSameColour" should "be true if all the slots are the same colour" in {
    val sameColourValues: Array[Colour] = Array(Colour.Black, Colour.Black, Colour.Black, Colour.Black)
    assert(FruitMachine.allTheSameColour(sameColourValues))
  }

  "allTheSameColour" should "be false if all the slots are not the same colour" in {
    val nonSameColourValues: Array[Colour] = Array(Colour.Black, Colour.Green, Colour.Black, Colour.Black)
    assert(!FruitMachine.allTheSameColour(nonSameColourValues))
  }

  "twoOrMoreSeq" should "be true if there are two or more adjacent colours" in {
    val twoOrMoreAdj1: Array[Colour] = Array(Colour.White, Colour.White, Colour.Yellow, Colour.Green)
    assert(FruitMachine.twoOrMoreSeq(twoOrMoreAdj1))
    val twoOrMoreAdj2: Array[Colour] = Array(Colour.White, Colour.Yellow, Colour.Yellow, Colour.Green)
    assert(FruitMachine.twoOrMoreSeq(twoOrMoreAdj2))
    val twoOrMoreAdj3: Array[Colour] = Array(Colour.Black, Colour.Yellow, Colour.Green, Colour.Green)
    assert(FruitMachine.twoOrMoreSeq(twoOrMoreAdj3))
  }

  "twoOrMoreSeq" should "be false if there are not two or more adjacent" in {
    val twoOrMoreNonAdj: Array[Colour] = Array(Colour.Black, Colour.Green, Colour.Black, Colour.Green)
    assert(!FruitMachine.allTheSameColour(twoOrMoreNonAdj))
  }

  "prizeMoneyFreePlays" should "give the correct values for (prizeMoney, freePlays, machineFloat)" in {
    val currentMachineFloat = 20
    val prizeMoney = 25
    val (newPrizeMoney, freePlays, machineFloat) = FruitMachine.prizeMoneyFreePlaysOwed(currentMachineFloat, prizeMoney)
    assert(newPrizeMoney.equals(20))
    assert(freePlays.equals(1))
    assert(machineFloat.equals(0))
  }

  "the user's balance" should "be updated after playing" in {
    val initialFloat = 100
    val fruitMachine = FruitMachine(initialFloat)
    val playCost = FruitMachine.PLAY_COST
    val userMoney = 20
    println("initial user money: "+userMoney)
    fruitMachine.join("user")
    var newUserBalance = userMoney - playCost + fruitMachine.play("user")
    println("new user balance: "+newUserBalance)
    newUserBalance should be >= (userMoney)
  }

  "the user" should "play until they have run out of money or free plays" in {
    val initialFloat = 100
    val fruitMachine = FruitMachine(initialFloat)
    val playCost = FruitMachine.PLAY_COST
    var userMoney = 20
    println("initial user money: " + userMoney)
    fruitMachine.join("user")
    while (userMoney >= playCost) do {
      userMoney = userMoney - playCost + fruitMachine.play("user")
      println("new user balance: $" + userMoney)
    }

  }

  "two users" should "play until they have run out of money or free plays" in {
    val initialFloat = 100
    val fruitMachine = FruitMachine(initialFloat)
    val playCost = FruitMachine.PLAY_COST
    val users = Array("alice", "bob").par
    users.foreach(user => {
      var userMoney = 20
      println("initial "+user+" money: " + userMoney)
      fruitMachine.join(user)
      while (userMoney >= playCost) do {
        userMoney = userMoney - playCost + fruitMachine.play(user)
        println("new "+user+" balance: $" + userMoney)
      }
    })

  }
}
