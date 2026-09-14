package legend.game.wmap;

import java.util.Arrays;

import static legend.game.Scus94491BpeSegment.rand;

final class WMapAtmosphere {
  private WMapAtmosphere() { }

  static WmapSmokeInstance60[] allocateSmoke() {
    final WmapSmokeInstance60[] instances = new WmapSmokeInstance60[48];

    Arrays.setAll(instances, i -> new WmapSmokeInstance60());

    //LAB_800eb9b8
    for(int i = 0; i < 48; i++) {
      final WmapSmokeInstance60 smoke = instances[i];

      //LAB_800eb9d4
      GsInitCoordinate2(null, smoke.coord2_00);

      //LAB_800eba0c
      //LAB_800ebaa0
      smoke.translationOffset_54.x =  rand() % 8 - 4;
      smoke.translationOffset_54.y = -rand() % 3 - 2;
      smoke.translationOffset_54.z =  rand() % 8 - 4;

      //LAB_800ebadc
      smoke.scaleAndColourFade_50 = rand() % 0x80;
    }
    return instances;
  }

  static void deleteSmoke(final WmapSmokeInstance60[] instances) {
    for(final WmapSmokeInstance60 smoke : instances) {
      if(smoke.objs[0] != null) {
        smoke.objs[0].delete();
      }

      if(smoke.objs[1] != null) {
        smoke.objs[1].delete();
      }
    }

  }
}
