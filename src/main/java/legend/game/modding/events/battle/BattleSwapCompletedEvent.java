package legend.game.modding.events.battle;

import legend.game.combat.Battle;
import legend.game.combat.bent.PlayerBattleEntity;
import legend.game.combat.encounters.Encounter;

/** Posted once after the incoming player's assets have loaded. Cancelling a menu never posts this event. */
public class BattleSwapCompletedEvent extends BattleStateEvent {
  public final BattleSwapEvent.Reason reason;
  public final PlayerBattleEntity player;

  public BattleSwapCompletedEvent(final Battle battle, final Encounter encounter, final BattleSwapEvent.Reason reason, final PlayerBattleEntity player) {
    super(battle, encounter);
    this.reason = reason;
    this.player = player;
  }
}
