package com.go.disney.disneycruise.widget.composables;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: DclColorScheme.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001d\u0010\u0007R\u001b\u0010\u001f\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0007R\u001b\u0010\"\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b#\u0010\u0007¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/widget/composables/DclColorScheme;", "", "<init>", "()V", "SNOWBALL_BLUE_NATIVE", "Landroidx/compose/ui/graphics/Color;", "getSNOWBALL_BLUE_NATIVE-0d7_KjU", "()J", "SNOWBALL_BLUE_NATIVE$delegate", "Lkotlin/Lazy;", "SNOWBALL_BLUE_ACTIVE", "getSNOWBALL_BLUE_ACTIVE-0d7_KjU", "SNOWBALL_BLUE_ACTIVE$delegate", "SNOWBALL_GRAY_ACTIVE", "getSNOWBALL_GRAY_ACTIVE-0d7_KjU", "SNOWBALL_GRAY_ACTIVE$delegate", "SNOWBALL_GRAY_DEFAULT", "getSNOWBALL_GRAY_DEFAULT-0d7_KjU", "SNOWBALL_GRAY_DEFAULT$delegate", "SNOWBALL_GRAY_SELECTED", "getSNOWBALL_GRAY_SELECTED-0d7_KjU", "SNOWBALL_GRAY_SELECTED$delegate", "SNOWBALL_GRAY_INACTIVE", "getSNOWBALL_GRAY_INACTIVE-0d7_KjU", "SNOWBALL_GRAY_INACTIVE$delegate", "SNOWBALL_ORANGE_ALERT", "getSNOWBALL_ORANGE_ALERT-0d7_KjU", "SNOWBALL_ORANGE_ALERT$delegate", "SNOWBALL_GOLD_ACTION", "getSNOWBALL_GOLD_ACTION-0d7_KjU", "SNOWBALL_GOLD_ACTION$delegate", "POLARIS_POLYMER_RED", "getPOLARIS_POLYMER_RED-0d7_KjU", "POLARIS_POLYMER_RED$delegate", "POLARIS_GREEN_ACTIVE", "getPOLARIS_GREEN_ACTIVE-0d7_KjU", "POLARIS_GREEN_ACTIVE$delegate", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DclColorScheme {
    public static final DclColorScheme INSTANCE = new DclColorScheme();

    /* JADX INFO: renamed from: SNOWBALL_BLUE_NATIVE$delegate, reason: from kotlin metadata */
    private static final Lazy SNOWBALL_BLUE_NATIVE = LazyKt.lazy(new Function0<Color>() { // from class: com.go.disney.disneycruise.widget.composables.DclColorScheme$SNOWBALL_BLUE_NATIVE$2
        public /* bridge */ /* synthetic */ Object invoke() {
            return Color.box-impl(m1814invoke0d7_KjU());
        }

        /* JADX INFO: renamed from: invoke-0d7_KjU, reason: not valid java name */
        public final long m1814invoke0d7_KjU() {
            return ColorKt.Color(4280630102L);
        }
    });

    /* JADX INFO: renamed from: SNOWBALL_BLUE_ACTIVE$delegate, reason: from kotlin metadata */
    private static final Lazy SNOWBALL_BLUE_ACTIVE = LazyKt.lazy(new Function0<Color>() { // from class: com.go.disney.disneycruise.widget.composables.DclColorScheme$SNOWBALL_BLUE_ACTIVE$2
        public /* bridge */ /* synthetic */ Object invoke() {
            return Color.box-impl(m1813invoke0d7_KjU());
        }

        /* JADX INFO: renamed from: invoke-0d7_KjU, reason: not valid java name */
        public final long m1813invoke0d7_KjU() {
            return ColorKt.Color(4279866583L);
        }
    });

    /* JADX INFO: renamed from: SNOWBALL_GRAY_ACTIVE$delegate, reason: from kotlin metadata */
    private static final Lazy SNOWBALL_GRAY_ACTIVE = LazyKt.lazy(new Function0<Color>() { // from class: com.go.disney.disneycruise.widget.composables.DclColorScheme$SNOWBALL_GRAY_ACTIVE$2
        public /* bridge */ /* synthetic */ Object invoke() {
            return Color.box-impl(m1816invoke0d7_KjU());
        }

        /* JADX INFO: renamed from: invoke-0d7_KjU, reason: not valid java name */
        public final long m1816invoke0d7_KjU() {
            return ColorKt.Color(4286747818L);
        }
    });

    /* JADX INFO: renamed from: SNOWBALL_GRAY_DEFAULT$delegate, reason: from kotlin metadata */
    private static final Lazy SNOWBALL_GRAY_DEFAULT = LazyKt.lazy(new Function0<Color>() { // from class: com.go.disney.disneycruise.widget.composables.DclColorScheme$SNOWBALL_GRAY_DEFAULT$2
        public /* bridge */ /* synthetic */ Object invoke() {
            return Color.box-impl(m1817invoke0d7_KjU());
        }

        /* JADX INFO: renamed from: invoke-0d7_KjU, reason: not valid java name */
        public final long m1817invoke0d7_KjU() {
            return ColorKt.Color(4288786368L);
        }
    });

    /* JADX INFO: renamed from: SNOWBALL_GRAY_SELECTED$delegate, reason: from kotlin metadata */
    private static final Lazy SNOWBALL_GRAY_SELECTED = LazyKt.lazy(new Function0<Color>() { // from class: com.go.disney.disneycruise.widget.composables.DclColorScheme$SNOWBALL_GRAY_SELECTED$2
        public /* bridge */ /* synthetic */ Object invoke() {
            return Color.box-impl(m1819invoke0d7_KjU());
        }

        /* JADX INFO: renamed from: invoke-0d7_KjU, reason: not valid java name */
        public final long m1819invoke0d7_KjU() {
            return ColorKt.Color(4284181629L);
        }
    });

    /* JADX INFO: renamed from: SNOWBALL_GRAY_INACTIVE$delegate, reason: from kotlin metadata */
    private static final Lazy SNOWBALL_GRAY_INACTIVE = LazyKt.lazy(new Function0<Color>() { // from class: com.go.disney.disneycruise.widget.composables.DclColorScheme$SNOWBALL_GRAY_INACTIVE$2
        public /* bridge */ /* synthetic */ Object invoke() {
            return Color.box-impl(m1818invoke0d7_KjU());
        }

        /* JADX INFO: renamed from: invoke-0d7_KjU, reason: not valid java name */
        public final long m1818invoke0d7_KjU() {
            return ColorKt.Color(4291876830L);
        }
    });

    /* JADX INFO: renamed from: SNOWBALL_ORANGE_ALERT$delegate, reason: from kotlin metadata */
    private static final Lazy SNOWBALL_ORANGE_ALERT = LazyKt.lazy(new Function0<Color>() { // from class: com.go.disney.disneycruise.widget.composables.DclColorScheme$SNOWBALL_ORANGE_ALERT$2
        public /* bridge */ /* synthetic */ Object invoke() {
            return Color.box-impl(m1820invoke0d7_KjU());
        }

        /* JADX INFO: renamed from: invoke-0d7_KjU, reason: not valid java name */
        public final long m1820invoke0d7_KjU() {
            return ColorKt.Color(4294919685L);
        }
    });

    /* JADX INFO: renamed from: SNOWBALL_GOLD_ACTION$delegate, reason: from kotlin metadata */
    private static final Lazy SNOWBALL_GOLD_ACTION = LazyKt.lazy(new Function0<Color>() { // from class: com.go.disney.disneycruise.widget.composables.DclColorScheme$SNOWBALL_GOLD_ACTION$2
        public /* bridge */ /* synthetic */ Object invoke() {
            return Color.box-impl(m1815invoke0d7_KjU());
        }

        /* JADX INFO: renamed from: invoke-0d7_KjU, reason: not valid java name */
        public final long m1815invoke0d7_KjU() {
            return ColorKt.Color(4290546218L);
        }
    });

    /* JADX INFO: renamed from: POLARIS_POLYMER_RED$delegate, reason: from kotlin metadata */
    private static final Lazy POLARIS_POLYMER_RED = LazyKt.lazy(new Function0<Color>() { // from class: com.go.disney.disneycruise.widget.composables.DclColorScheme$POLARIS_POLYMER_RED$2
        public /* bridge */ /* synthetic */ Object invoke() {
            return Color.box-impl(m1812invoke0d7_KjU());
        }

        /* JADX INFO: renamed from: invoke-0d7_KjU, reason: not valid java name */
        public final long m1812invoke0d7_KjU() {
            return ColorKt.Color(4291822107L);
        }
    });

    /* JADX INFO: renamed from: POLARIS_GREEN_ACTIVE$delegate, reason: from kotlin metadata */
    private static final Lazy POLARIS_GREEN_ACTIVE = LazyKt.lazy(new Function0<Color>() { // from class: com.go.disney.disneycruise.widget.composables.DclColorScheme$POLARIS_GREEN_ACTIVE$2
        public /* bridge */ /* synthetic */ Object invoke() {
            return Color.box-impl(m1811invoke0d7_KjU());
        }

        /* JADX INFO: renamed from: invoke-0d7_KjU, reason: not valid java name */
        public final long m1811invoke0d7_KjU() {
            return ColorKt.Color(4281837671L);
        }
    });
    public static final int $stable = 8;

    private DclColorScheme() {
    }

    /* JADX INFO: renamed from: getSNOWBALL_BLUE_NATIVE-0d7_KjU, reason: not valid java name */
    public final long m1804getSNOWBALL_BLUE_NATIVE0d7_KjU() {
        return ((Color) SNOWBALL_BLUE_NATIVE.getValue()).unbox-impl();
    }

    /* JADX INFO: renamed from: getSNOWBALL_BLUE_ACTIVE-0d7_KjU, reason: not valid java name */
    public final long m1803getSNOWBALL_BLUE_ACTIVE0d7_KjU() {
        return ((Color) SNOWBALL_BLUE_ACTIVE.getValue()).unbox-impl();
    }

    /* JADX INFO: renamed from: getSNOWBALL_GRAY_ACTIVE-0d7_KjU, reason: not valid java name */
    public final long m1806getSNOWBALL_GRAY_ACTIVE0d7_KjU() {
        return ((Color) SNOWBALL_GRAY_ACTIVE.getValue()).unbox-impl();
    }

    /* JADX INFO: renamed from: getSNOWBALL_GRAY_DEFAULT-0d7_KjU, reason: not valid java name */
    public final long m1807getSNOWBALL_GRAY_DEFAULT0d7_KjU() {
        return ((Color) SNOWBALL_GRAY_DEFAULT.getValue()).unbox-impl();
    }

    /* JADX INFO: renamed from: getSNOWBALL_GRAY_SELECTED-0d7_KjU, reason: not valid java name */
    public final long m1809getSNOWBALL_GRAY_SELECTED0d7_KjU() {
        return ((Color) SNOWBALL_GRAY_SELECTED.getValue()).unbox-impl();
    }

    /* JADX INFO: renamed from: getSNOWBALL_GRAY_INACTIVE-0d7_KjU, reason: not valid java name */
    public final long m1808getSNOWBALL_GRAY_INACTIVE0d7_KjU() {
        return ((Color) SNOWBALL_GRAY_INACTIVE.getValue()).unbox-impl();
    }

    /* JADX INFO: renamed from: getSNOWBALL_ORANGE_ALERT-0d7_KjU, reason: not valid java name */
    public final long m1810getSNOWBALL_ORANGE_ALERT0d7_KjU() {
        return ((Color) SNOWBALL_ORANGE_ALERT.getValue()).unbox-impl();
    }

    /* JADX INFO: renamed from: getSNOWBALL_GOLD_ACTION-0d7_KjU, reason: not valid java name */
    public final long m1805getSNOWBALL_GOLD_ACTION0d7_KjU() {
        return ((Color) SNOWBALL_GOLD_ACTION.getValue()).unbox-impl();
    }

    /* JADX INFO: renamed from: getPOLARIS_POLYMER_RED-0d7_KjU, reason: not valid java name */
    public final long m1802getPOLARIS_POLYMER_RED0d7_KjU() {
        return ((Color) POLARIS_POLYMER_RED.getValue()).unbox-impl();
    }

    /* JADX INFO: renamed from: getPOLARIS_GREEN_ACTIVE-0d7_KjU, reason: not valid java name */
    public final long m1801getPOLARIS_GREEN_ACTIVE0d7_KjU() {
        return ((Color) POLARIS_GREEN_ACTIVE.getValue()).unbox-impl();
    }
}
