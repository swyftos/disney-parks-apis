package com.disney.wdpro.support.myplanservice;

import com.disney.wdpro.support.R;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DEFAULT_PASS' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001eBI\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fj\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/myplanservice/AnnualPassType;", "", "productTypeId", "", "defaultBackgroundRes", "", "optDefaultBackgroundRes", "expiredBackgroundRes", "footColor", "footBackgroundRes", "passActiveRes", "analyticsId", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIIILjava/lang/String;)V", "getProductTypeId", "()Ljava/lang/String;", "getDefaultBackgroundRes", "()I", "getOptDefaultBackgroundRes", "getExpiredBackgroundRes", "getFootColor", "getFootBackgroundRes", "getPassActiveRes", "getAnalyticsId", "PEARL_PASS_TYPE", "GOLD_PASS", "SILVER_PASS", "DIAMOND_PASS", "CRYSTAL_PASS", "DEFAULT_PASS", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnnualPassType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AnnualPassType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final AnnualPassType DEFAULT_PASS;
    private static final HashMap<String, AnnualPassType> LOOK_UP;
    private final String analyticsId;
    private final int defaultBackgroundRes;
    private final int expiredBackgroundRes;
    private final int footBackgroundRes;
    private final int footColor;
    private final int optDefaultBackgroundRes;
    private final int passActiveRes;
    private final String productTypeId;
    public static final AnnualPassType PEARL_PASS_TYPE = new AnnualPassType("PEARL_PASS_TYPE", 0, AnnualPassProductTypeConstants.PEARL_PASS_TYPE, R.drawable.pass_pearl_background, R.drawable.opt_pass_pear_background, R.drawable.pass_pearl_expired_background, 0, R.drawable.pass_pearl_background_bottom, R.drawable.pass_pearl_active_btn_bg, "");
    public static final AnnualPassType GOLD_PASS = new AnnualPassType("GOLD_PASS", 1, AnnualPassProductTypeConstants.GOLD_PASS_TYPE, R.drawable.pass_gold_background, R.drawable.opt_pass_default_background, R.drawable.pass_gold_expired_background, 0, R.drawable.pass_gold_background_bottom, R.drawable.pass_gold_active_btn_bg, "");
    public static final AnnualPassType SILVER_PASS = new AnnualPassType("SILVER_PASS", 2, AnnualPassProductTypeConstants.SILVER_PASS_TYPE, R.drawable.pass_silver_background, R.drawable.opt_pass_default_background, R.drawable.pass_silver_expired_background, 0, R.drawable.pass_silver_background_bottom, R.drawable.pass_silver_active_btn_bg, "");
    public static final AnnualPassType DIAMOND_PASS = new AnnualPassType("DIAMOND_PASS", 3, AnnualPassProductTypeConstants.DIAMOND_PASS_TYPE, R.drawable.pass_diamond_background, R.drawable.opt_pass_diamond_background, R.drawable.pass_diamond_expired_background, 0, R.drawable.pass_diamond_background_bottom, R.drawable.pass_diamond_active_btn_bg, "");
    public static final AnnualPassType CRYSTAL_PASS = new AnnualPassType("CRYSTAL_PASS", 4, AnnualPassProductTypeConstants.CRYSTAL_PASS_TYPE, R.drawable.pass_crystal_background, R.drawable.opt_pass_crystal_background, R.drawable.pass_crystal_expired_background, 0, R.drawable.pass_crystal_background_bottom, R.drawable.pass_crystal_active_btn_bg, "");

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u0006RP\u0010\u0004\u001aB\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b \u0007* \u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/myplanservice/AnnualPassType$Companion;", "", "<init>", "()V", "LOOK_UP", "Ljava/util/HashMap;", "", "kotlin.jvm.PlatformType", "Lcom/disney/wdpro/support/myplanservice/AnnualPassType;", "Ljava/util/HashMap;", "valueFor", "status", "valueForFacialPass", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AnnualPassType valueFor(String status) {
            Intrinsics.checkNotNullParameter(status, "status");
            if (((AnnualPassType) AnnualPassType.LOOK_UP.get(status)) == null) {
                return AnnualPassType.DEFAULT_PASS;
            }
            Object obj = AnnualPassType.LOOK_UP.get(status);
            Intrinsics.checkNotNull(obj);
            return (AnnualPassType) obj;
        }

        public final AnnualPassType valueForFacialPass(String status) {
            Intrinsics.checkNotNullParameter(status, "status");
            if (((AnnualPassType) AnnualPassType.LOOK_UP.get(status)) == null) {
                return null;
            }
            Object obj = AnnualPassType.LOOK_UP.get(status);
            Intrinsics.checkNotNull(obj);
            return (AnnualPassType) obj;
        }
    }

    private static final /* synthetic */ AnnualPassType[] $values() {
        return new AnnualPassType[]{PEARL_PASS_TYPE, GOLD_PASS, SILVER_PASS, DIAMOND_PASS, CRYSTAL_PASS, DEFAULT_PASS};
    }

    static {
        int i = R.drawable.pass_default_background;
        DEFAULT_PASS = new AnnualPassType("DEFAULT_PASS", 5, AnnualPassProductTypeConstants.DEFAULT_ANNUAL_PASS, i, R.drawable.opt_pass_default_background, i, 0, R.drawable.pass_default_bottom_background, R.drawable.pass_crystal_active_btn_bg, "");
        AnnualPassType[] annualPassTypeArr$values = $values();
        $VALUES = annualPassTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(annualPassTypeArr$values);
        INSTANCE = new Companion(null);
        LOOK_UP = Maps.newHashMap();
        Iterator it = EnumSet.allOf(AnnualPassType.class).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AnnualPassType annualPassType = (AnnualPassType) it.next();
            Preconditions.checkState(LOOK_UP.put(annualPassType.productTypeId, annualPassType) == null, "MyPlanPassType needs to be unique", new Object[0]);
        }
    }

    private AnnualPassType(String str, int i, String str2, int i2, int i3, int i4, int i5, int i6, int i7, String str3) {
        super(str, i);
        this.productTypeId = str2;
        this.defaultBackgroundRes = i2;
        this.optDefaultBackgroundRes = i3;
        this.expiredBackgroundRes = i4;
        this.footColor = i5;
        this.footBackgroundRes = i6;
        this.passActiveRes = i7;
        this.analyticsId = str3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AnnualPassType valueOf(String str) {
        return (AnnualPassType) Enum.valueOf(AnnualPassType.class, str);
    }

    public static AnnualPassType[] values() {
        return (AnnualPassType[]) $VALUES.clone();
    }

    public final String getAnalyticsId() {
        return this.analyticsId;
    }

    public final int getDefaultBackgroundRes() {
        return this.defaultBackgroundRes;
    }

    public final int getExpiredBackgroundRes() {
        return this.expiredBackgroundRes;
    }

    public final int getFootBackgroundRes() {
        return this.footBackgroundRes;
    }

    public final int getFootColor() {
        return this.footColor;
    }

    public final int getOptDefaultBackgroundRes() {
        return this.optDefaultBackgroundRes;
    }

    public final int getPassActiveRes() {
        return this.passActiveRes;
    }

    public final String getProductTypeId() {
        return this.productTypeId;
    }
}
