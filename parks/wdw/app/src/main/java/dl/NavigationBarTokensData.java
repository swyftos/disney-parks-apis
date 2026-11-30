package dl;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: dl.d, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b*\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u00013B\u0087\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\u0006\u0010 \u001a\u00020\u0002\u0012\u0006\u0010!\u001a\u00020\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010'¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b1\u00102R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00106R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u00106R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u00104\u001a\u0004\b<\u00106R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b3\u0010>R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u00104\u001a\u0004\b7\u00106R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b?\u00106R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u00104\u001a\u0004\b@\u00106R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u00104\u001a\u0004\bA\u00106R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u00104\u001a\u0004\bC\u00106R\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b?\u0010=\u001a\u0004\bB\u0010>R\u0017\u0010\u000f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b@\u0010=\u001a\u0004\b9\u0010>R\u0017\u0010\u0010\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bC\u0010=\u001a\u0004\b;\u0010>R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u00104\u001a\u0004\bE\u00106R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u00104\u001a\u0004\bG\u00106R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u00104\u001a\u0004\bI\u00106R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bJ\u00104\u001a\u0004\bK\u00106R\u0017\u0010\u0015\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bK\u0010=\u001a\u0004\bL\u0010>R\u0017\u0010\u0016\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bM\u0010=\u001a\u0004\b4\u0010>R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bN\u00104\u001a\u0004\bJ\u00106R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bD\u00102R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bQ\u00104\u001a\u0004\bF\u00106R\u0017\u0010\u001b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bR\u0010=\u001a\u0004\bH\u0010>R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bS\u00104\u001a\u0004\bN\u00106R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bL\u00104\u001a\u0004\bM\u00106R\u0017\u0010\u001e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bT\u0010=\u001a\u0004\bO\u0010>R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bI\u00104\u001a\u0004\bS\u00106R\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u00104\u001a\u0004\bR\u00106R\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u00104\u001a\u0004\bQ\u00106R\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b4\u0010U\u001a\u0004\bT\u0010VR\u0019\u0010$\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\bW\u0010U\u001a\u0004\bW\u0010V¨\u0006X"}, d2 = {"Ldl/d;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "containerPaddingLeft", "containerPaddingRight", "containerPaddingTop", "containerPaddingBottom", C4Constants.LogDomain.DEFAULT, "containerBackgroundColor", "containerBorderRadius", "containerShadowOffsetX", "containerShadowOffsetY", "containerShadowBlurRadius", "containerShadowSpread", "containerShadowColor", "containerGradientStop1Color", "containerGradientStop2Color", "tabWidth", "tabPaddingTop", "tabPaddingBottom", "iconToLabelSpacing", "selectedTextColor", "unselectedTextColor", "iconSize", C4Constants.LogDomain.DEFAULT, "fontFamily", "fontSize", "fontWeight", "lineHeight", "letterSpacing", "notificationIndicatorAlertBackgroundColor", "notificationIndicatorXSmallMinWidth", "notificationIndicatorXSmallMinHeight", "notificationIndicatorCornerRadius", "Ldl/e;", "selectedTypography", "unselectedTypography", "<init>", "(DDDDJDDDDDJJJDDDDJJDLjava/lang/String;DJDDJDDDLdl/e;Ldl/e;)V", C4Constants.LogDomain.DEFAULT, "F", "()Ljava/util/List;", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "D", "f", "()D", "b", "g", "c", "h", "d", "e", "J", "()J", "k", "l", "i", "j", "m", "n", BaseTLSIdentity.CERT_ATTRIBUTE_COUNTRY, "o", "B", "p", "A", "q", "r", "y", "s", "t", "u", "Ljava/lang/String;", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "w", "x", "z", "Ldl/e;", "()Ldl/e;", "E", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class NavigationBarTokensData {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    private final double notificationIndicatorXSmallMinWidth;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    private final double notificationIndicatorXSmallMinHeight;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    private final double notificationIndicatorCornerRadius;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    @Nullable
    private final TabBarTypographyData selectedTypography;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    @Nullable
    private final TabBarTypographyData unselectedTypography;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final double containerPaddingLeft;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final double containerPaddingRight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final double containerPaddingTop;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final double containerPaddingBottom;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final long containerBackgroundColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final double containerBorderRadius;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final double containerShadowOffsetX;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final double containerShadowOffsetY;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final double containerShadowBlurRadius;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final double containerShadowSpread;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final long containerShadowColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final long containerGradientStop1Color;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final long containerGradientStop2Color;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final double tabWidth;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private final double tabPaddingTop;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private final double tabPaddingBottom;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private final double iconToLabelSpacing;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    private final long selectedTextColor;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    private final long unselectedTextColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    private final double iconSize;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    @NotNull
    private final String fontFamily;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    private final double fontSize;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    private final long fontWeight;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    private final double lineHeight;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    private final double letterSpacing;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    private final long notificationIndicatorAlertBackgroundColor;

    /* JADX INFO: renamed from: dl.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ldl/d$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "pigeonVar_list", "Ldl/d;", "a", "(Ljava/util/List;)Ldl/d;", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NavigationBarTokensData a(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            Object obj = pigeonVar_list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue = ((Double) obj).doubleValue();
            Object obj2 = pigeonVar_list.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue2 = ((Double) obj2).doubleValue();
            Object obj3 = pigeonVar_list.get(2);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue3 = ((Double) obj3).doubleValue();
            Object obj4 = pigeonVar_list.get(3);
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue4 = ((Double) obj4).doubleValue();
            Object obj5 = pigeonVar_list.get(4);
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj5).longValue();
            Object obj6 = pigeonVar_list.get(5);
            Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue5 = ((Double) obj6).doubleValue();
            Object obj7 = pigeonVar_list.get(6);
            Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue6 = ((Double) obj7).doubleValue();
            Object obj8 = pigeonVar_list.get(7);
            Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue7 = ((Double) obj8).doubleValue();
            Object obj9 = pigeonVar_list.get(8);
            Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue8 = ((Double) obj9).doubleValue();
            Object obj10 = pigeonVar_list.get(9);
            Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue9 = ((Double) obj10).doubleValue();
            Object obj11 = pigeonVar_list.get(10);
            Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue2 = ((Long) obj11).longValue();
            Object obj12 = pigeonVar_list.get(11);
            Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue3 = ((Long) obj12).longValue();
            Object obj13 = pigeonVar_list.get(12);
            Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue4 = ((Long) obj13).longValue();
            Object obj14 = pigeonVar_list.get(13);
            Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue10 = ((Double) obj14).doubleValue();
            Object obj15 = pigeonVar_list.get(14);
            Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue11 = ((Double) obj15).doubleValue();
            Object obj16 = pigeonVar_list.get(15);
            Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue12 = ((Double) obj16).doubleValue();
            Object obj17 = pigeonVar_list.get(16);
            Intrinsics.checkNotNull(obj17, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue13 = ((Double) obj17).doubleValue();
            Object obj18 = pigeonVar_list.get(17);
            Intrinsics.checkNotNull(obj18, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue5 = ((Long) obj18).longValue();
            Object obj19 = pigeonVar_list.get(18);
            Intrinsics.checkNotNull(obj19, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue6 = ((Long) obj19).longValue();
            Object obj20 = pigeonVar_list.get(19);
            Intrinsics.checkNotNull(obj20, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue14 = ((Double) obj20).doubleValue();
            Object obj21 = pigeonVar_list.get(20);
            Intrinsics.checkNotNull(obj21, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj21;
            Object obj22 = pigeonVar_list.get(21);
            Intrinsics.checkNotNull(obj22, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue15 = ((Double) obj22).doubleValue();
            Object obj23 = pigeonVar_list.get(22);
            Intrinsics.checkNotNull(obj23, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue7 = ((Long) obj23).longValue();
            Object obj24 = pigeonVar_list.get(23);
            Intrinsics.checkNotNull(obj24, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue16 = ((Double) obj24).doubleValue();
            Object obj25 = pigeonVar_list.get(24);
            Intrinsics.checkNotNull(obj25, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue17 = ((Double) obj25).doubleValue();
            Object obj26 = pigeonVar_list.get(25);
            Intrinsics.checkNotNull(obj26, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue8 = ((Long) obj26).longValue();
            Object obj27 = pigeonVar_list.get(26);
            Intrinsics.checkNotNull(obj27, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue18 = ((Double) obj27).doubleValue();
            Object obj28 = pigeonVar_list.get(27);
            Intrinsics.checkNotNull(obj28, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue19 = ((Double) obj28).doubleValue();
            Object obj29 = pigeonVar_list.get(28);
            Intrinsics.checkNotNull(obj29, "null cannot be cast to non-null type kotlin.Double");
            return new NavigationBarTokensData(dDoubleValue, dDoubleValue2, dDoubleValue3, dDoubleValue4, jLongValue, dDoubleValue5, dDoubleValue6, dDoubleValue7, dDoubleValue8, dDoubleValue9, jLongValue2, jLongValue3, jLongValue4, dDoubleValue10, dDoubleValue11, dDoubleValue12, dDoubleValue13, jLongValue5, jLongValue6, dDoubleValue14, str, dDoubleValue15, jLongValue7, dDoubleValue16, dDoubleValue17, jLongValue8, dDoubleValue18, dDoubleValue19, ((Double) obj29).doubleValue(), (TabBarTypographyData) pigeonVar_list.get(29), (TabBarTypographyData) pigeonVar_list.get(30));
        }

        private Companion() {
        }
    }

    public NavigationBarTokensData(double d, double d2, double d3, double d4, long j, double d5, double d6, double d7, double d8, double d9, long j2, long j3, long j4, double d10, double d11, double d12, double d13, long j5, long j6, double d14, @NotNull String str, double d15, long j7, double d16, double d17, long j8, double d18, double d19, double d20, @Nullable TabBarTypographyData tabBarTypographyData, @Nullable TabBarTypographyData tabBarTypographyData2) {
        Intrinsics.checkNotNullParameter(str, "fontFamily");
        this.containerPaddingLeft = d;
        this.containerPaddingRight = d2;
        this.containerPaddingTop = d3;
        this.containerPaddingBottom = d4;
        this.containerBackgroundColor = j;
        this.containerBorderRadius = d5;
        this.containerShadowOffsetX = d6;
        this.containerShadowOffsetY = d7;
        this.containerShadowBlurRadius = d8;
        this.containerShadowSpread = d9;
        this.containerShadowColor = j2;
        this.containerGradientStop1Color = j3;
        this.containerGradientStop2Color = j4;
        this.tabWidth = d10;
        this.tabPaddingTop = d11;
        this.tabPaddingBottom = d12;
        this.iconToLabelSpacing = d13;
        this.selectedTextColor = j5;
        this.unselectedTextColor = j6;
        this.iconSize = d14;
        this.fontFamily = str;
        this.fontSize = d15;
        this.fontWeight = j7;
        this.lineHeight = d16;
        this.letterSpacing = d17;
        this.notificationIndicatorAlertBackgroundColor = j8;
        this.notificationIndicatorXSmallMinWidth = d18;
        this.notificationIndicatorXSmallMinHeight = d19;
        this.notificationIndicatorCornerRadius = d20;
        this.selectedTypography = tabBarTypographyData;
        this.unselectedTypography = tabBarTypographyData2;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final double getTabPaddingBottom() {
        return this.tabPaddingBottom;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final double getTabPaddingTop() {
        return this.tabPaddingTop;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final double getTabWidth() {
        return this.tabWidth;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final long getUnselectedTextColor() {
        return this.unselectedTextColor;
    }

    @Nullable
    /* JADX INFO: renamed from: E, reason: from getter */
    public final TabBarTypographyData getUnselectedTypography() {
        return this.unselectedTypography;
    }

    @NotNull
    public final List<Object> F() {
        return CollectionsKt.listOf(new Object[]{Double.valueOf(this.containerPaddingLeft), Double.valueOf(this.containerPaddingRight), Double.valueOf(this.containerPaddingTop), Double.valueOf(this.containerPaddingBottom), Long.valueOf(this.containerBackgroundColor), Double.valueOf(this.containerBorderRadius), Double.valueOf(this.containerShadowOffsetX), Double.valueOf(this.containerShadowOffsetY), Double.valueOf(this.containerShadowBlurRadius), Double.valueOf(this.containerShadowSpread), Long.valueOf(this.containerShadowColor), Long.valueOf(this.containerGradientStop1Color), Long.valueOf(this.containerGradientStop2Color), Double.valueOf(this.tabWidth), Double.valueOf(this.tabPaddingTop), Double.valueOf(this.tabPaddingBottom), Double.valueOf(this.iconToLabelSpacing), Long.valueOf(this.selectedTextColor), Long.valueOf(this.unselectedTextColor), Double.valueOf(this.iconSize), this.fontFamily, Double.valueOf(this.fontSize), Long.valueOf(this.fontWeight), Double.valueOf(this.lineHeight), Double.valueOf(this.letterSpacing), Long.valueOf(this.notificationIndicatorAlertBackgroundColor), Double.valueOf(this.notificationIndicatorXSmallMinWidth), Double.valueOf(this.notificationIndicatorXSmallMinHeight), Double.valueOf(this.notificationIndicatorCornerRadius), this.selectedTypography, this.unselectedTypography});
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getContainerBackgroundColor() {
        return this.containerBackgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getContainerBorderRadius() {
        return this.containerBorderRadius;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getContainerGradientStop1Color() {
        return this.containerGradientStop1Color;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getContainerGradientStop2Color() {
        return this.containerGradientStop2Color;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final double getContainerPaddingBottom() {
        return this.containerPaddingBottom;
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof NavigationBarTokensData)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        return g.a.a(F(), ((NavigationBarTokensData) other).F());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final double getContainerPaddingLeft() {
        return this.containerPaddingLeft;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final double getContainerPaddingRight() {
        return this.containerPaddingRight;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final double getContainerPaddingTop() {
        return this.containerPaddingTop;
    }

    public int hashCode() {
        return F().hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final double getContainerShadowBlurRadius() {
        return this.containerShadowBlurRadius;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getContainerShadowColor() {
        return this.containerShadowColor;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final double getContainerShadowOffsetX() {
        return this.containerShadowOffsetX;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final double getContainerShadowOffsetY() {
        return this.containerShadowOffsetY;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final double getContainerShadowSpread() {
        return this.containerShadowSpread;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getFontFamily() {
        return this.fontFamily;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final double getFontSize() {
        return this.fontSize;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final long getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final double getIconSize() {
        return this.iconSize;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final double getIconToLabelSpacing() {
        return this.iconToLabelSpacing;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final double getLetterSpacing() {
        return this.letterSpacing;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final double getLineHeight() {
        return this.lineHeight;
    }

    @NotNull
    public String toString() {
        return "NavigationBarTokensData(containerPaddingLeft=" + this.containerPaddingLeft + ", containerPaddingRight=" + this.containerPaddingRight + ", containerPaddingTop=" + this.containerPaddingTop + ", containerPaddingBottom=" + this.containerPaddingBottom + ", containerBackgroundColor=" + this.containerBackgroundColor + ", containerBorderRadius=" + this.containerBorderRadius + ", containerShadowOffsetX=" + this.containerShadowOffsetX + ", containerShadowOffsetY=" + this.containerShadowOffsetY + ", containerShadowBlurRadius=" + this.containerShadowBlurRadius + ", containerShadowSpread=" + this.containerShadowSpread + ", containerShadowColor=" + this.containerShadowColor + ", containerGradientStop1Color=" + this.containerGradientStop1Color + ", containerGradientStop2Color=" + this.containerGradientStop2Color + ", tabWidth=" + this.tabWidth + ", tabPaddingTop=" + this.tabPaddingTop + ", tabPaddingBottom=" + this.tabPaddingBottom + ", iconToLabelSpacing=" + this.iconToLabelSpacing + ", selectedTextColor=" + this.selectedTextColor + ", unselectedTextColor=" + this.unselectedTextColor + ", iconSize=" + this.iconSize + ", fontFamily=" + this.fontFamily + ", fontSize=" + this.fontSize + ", fontWeight=" + this.fontWeight + ", lineHeight=" + this.lineHeight + ", letterSpacing=" + this.letterSpacing + ", notificationIndicatorAlertBackgroundColor=" + this.notificationIndicatorAlertBackgroundColor + ", notificationIndicatorXSmallMinWidth=" + this.notificationIndicatorXSmallMinWidth + ", notificationIndicatorXSmallMinHeight=" + this.notificationIndicatorXSmallMinHeight + ", notificationIndicatorCornerRadius=" + this.notificationIndicatorCornerRadius + ", selectedTypography=" + this.selectedTypography + ", unselectedTypography=" + this.unselectedTypography + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final long getNotificationIndicatorAlertBackgroundColor() {
        return this.notificationIndicatorAlertBackgroundColor;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final double getNotificationIndicatorCornerRadius() {
        return this.notificationIndicatorCornerRadius;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final double getNotificationIndicatorXSmallMinHeight() {
        return this.notificationIndicatorXSmallMinHeight;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final double getNotificationIndicatorXSmallMinWidth() {
        return this.notificationIndicatorXSmallMinWidth;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final long getSelectedTextColor() {
        return this.selectedTextColor;
    }

    @Nullable
    /* JADX INFO: renamed from: z, reason: from getter */
    public final TabBarTypographyData getSelectedTypography() {
        return this.selectedTypography;
    }
}
