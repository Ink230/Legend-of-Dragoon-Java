package legend.lodmod.battleactions;

import legend.game.combat.Battle;
import legend.game.combat.bent.PlayerBattleEntity;
import legend.game.combat.ui.BattleActionUseFlowControl;
import legend.game.combat.ui.CharSwapListMenu;
import legend.game.modding.events.battle.BattleSwapEvent;

public class ChangeCharacterBattleAction extends SeveredBattleAction {
  public ChangeCharacterBattleAction() {
    super(2, 3);
  }

  @Override
  public BattleActionUseFlowControl use(final Battle battle, final PlayerBattleEntity player) {
    if(!CharSwapListMenu.canUseCharSwap(player)) {
      return BattleActionUseFlowControl.FAIL;
    }

    final BattleSwapEvent event = CharSwapListMenu.requestSwap(player, BattleSwapEvent.Reason.VOLUNTARY);
    if(event.disabled || event.replacement != -1 && !event.candidates.contains(event.replacement)) {
      return BattleActionUseFlowControl.FAIL;
    }

    battle.hud.initListMenu(player, 3);
    if(event.replacement != -1) {
      ((CharSwapListMenu)battle.hud.listMenu_800c6b60).selectReplacement(event);
    }
    return BattleActionUseFlowControl.PAUSE_SCRIPT;
  }
}
