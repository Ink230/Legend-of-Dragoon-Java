package legend.game.modding.events.battle;

import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.IntLists;
import legend.game.combat.Battle;
import legend.game.combat.bent.PlayerBattleEntity;
import legend.game.combat.encounters.Encounter;

/** Select a living reserve before opening the swap menu or between combat turns. */
public class BattleSwapEvent extends BattleStateEvent {
  public enum Reason {
    VOLUNTARY, TURN_END, DEATH,
  }

  public final Reason reason;
  public final PlayerBattleEntity player;
  /** Eligible character indices in the campaign roster. May be empty. */
  public final IntList candidates;
  /** A candidate index, or -1 to keep the menu for voluntary swaps and skip automatic swaps. */
  public int replacement = -1;
  public boolean disabled;

  public BattleSwapEvent(final Battle battle, final Encounter encounter, final Reason reason, final PlayerBattleEntity player, final IntList candidates) {
    super(battle, encounter);
    this.reason = reason;
    this.player = player;
    this.candidates = IntLists.unmodifiable(candidates);
  }
}
