package gu.com

import gu.com.FruitMachine.{allDistinct, allTheSameColour, spinFourSlots, twoOrMoreSeq}

import scala.language.postfixOps
import scala.util.Random
import scala.collection.mutable


enum Colour:
  case Black, White, Green, Yellow

class FruitMachine(var machineFloat: Int):
  private var slots: Array[Colour] = spinFourSlots()
  val freePlays: mutable.Map[String, Int] = mutable.Map[String, Int]().withDefaultValue(0)

  private def slotsStr(): String =
    "[" + slots.mkString(" ") + "]"

  private def hasJoined(user: String): Boolean =
    freePlays.contains(user)

  def join(user: String): Boolean =
    if hasJoined(user) then {
      false
    } else {
      freePlays(user) = 0
      true
    }


  def play(user: String): Int = {
    if !hasJoined(user) then {
      throw Exception(user + " has not joined! call join() first")
    }
    if freePlays(user) > 0 then {
      println("You have " + freePlays(user) + " free plays! Played for free")
      freePlays(user) -= 1
    } else {
      println("You played for $" + FruitMachine.PLAY_COST)
      this.machineFloat += FruitMachine.PLAY_COST
    }

    // spin
    this.slots = spinFourSlots()
    println(slotsStr())
    // jackpot
    if (allTheSameColour(this.slots)) {
      println("All the same colour! ")
      val prizeMoney = this.machineFloat
      this.machineFloat -= prizeMoney
      println("Jackpot! $" + prizeMoney)
      prizeMoney
    }
    // unique
    else if (allDistinct(this.slots)) {
      val prizeMoney = this.machineFloat / 2
      this.machineFloat -= prizeMoney
      println("All distinct colours! Half jackpot $"+prizeMoney)
      prizeMoney
    }
    else if (twoOrMoreSeq(this.slots)) {
      val prizeMoney = FruitMachine.PLAY_COST * 5
      println("Two or more adjacent! You win $"+prizeMoney)
      var (newPrizeMoney, freePlaysOwed, newMachineFloat) = FruitMachine.prizeMoneyFreePlaysOwed(this.machineFloat, prizeMoney)
      freePlays(user) = freePlays(user) + freePlaysOwed
      machineFloat = newMachineFloat
      if (freePlaysOwed > 0) {
        println("Not enough prize money to pay out! You get $" + prizeMoney + " and " + freePlaysOwed + " free plays")
      }
      newPrizeMoney
    }
    else { // no prize
      println("Nothing matched! ")
      0
    }
  }


object FruitMachine:
  val PLAY_COST = 5

  private def spinOneSlot(): Colour =
    val randomColourIndex = Random.nextInt(Colour.values.length)
    val randomColour = Colour.fromOrdinal(randomColourIndex)
    randomColour

  def spinFourSlots(): Array[Colour] = {
    val randomColour = spinOneSlot()
    val fourSlots: Array[Colour] = Array.range(0, 4).map(_ => spinOneSlot())
    fourSlots
  }

  def allDistinct(slots: Array[Colour]): Boolean = {
    val uniqueSlotValues = slots.distinct
    uniqueSlotValues.length == 4
  }

  def allTheSameColour(slots: Array[Colour]): Boolean = {
    val uniqueSlotValues = slots.distinct
    uniqueSlotValues.length == 1
  }

  def twoOrMoreSeq(slots: Array[Colour]): Boolean = {
    var twoOrMore = false
    var previousColour = slots(0)
    for i <- Range(1, slots.length) do {
      previousColour = slots(i - 1)
      val currentColour = slots(i)
      if (previousColour == currentColour) {
        twoOrMore = true
      }
    }
    twoOrMore
  }

  def prizeMoneyFreePlaysOwed(machineFloat: Int, prizeMoney: Int): (Int, Int, Int) = {
    println("prize money is: " + prizeMoney+", machineFloat is: "+machineFloat)
    if prizeMoney > machineFloat then {
      // If the machine does not have enough money to pay a prize it should credit the player with a
      // number of free plays equal to the difference between the full prize and the amount of money available.
      // This does not affect a jackpot win.
      val prizeDifference = prizeMoney - machineFloat
      println("money owed is: " + prizeDifference)
      val newPrizeMoney = machineFloat
      println("money paid out is: " + prizeMoney)
      val newMachineFloat = machineFloat - newPrizeMoney
      println("new machineFloat is: " + newMachineFloat)

      val freePlays = Math.floor(prizeDifference / PLAY_COST).intValue()
      println("free plays owed is: " + freePlays)
      return (newPrizeMoney, freePlays, newMachineFloat)
    }
    val newMachineFloat = machineFloat - prizeMoney
    (prizeMoney, 0, newMachineFloat)
  }

  object Main {
    def main(args: Array[String]): Unit = {

    }

    def whereWeLive = "Mars"
  }
