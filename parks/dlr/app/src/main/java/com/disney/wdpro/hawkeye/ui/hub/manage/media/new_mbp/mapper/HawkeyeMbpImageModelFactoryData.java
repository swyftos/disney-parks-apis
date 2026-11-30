package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper;

import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.n, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001B\u008c\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012u\u0010\u0010\u001aq\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0086\u0001\u0010\u0010\u001aq\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/n;", "", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "mbpDevices", "Lkotlin/Function5;", "", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "skuName", "", "isSelected", "isActivated", "", "currentPosition", "bandCount", "mediaAccessibilityProvider", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function5;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function5;", "b", "()Lkotlin/jvm/functions/Function5;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMbpImageModelFactoryData {
    public static final int $stable = 8;

    @NotNull
    private final List<HawkeyeMbpBaseInfoWithPhysicalDevice> mbpDevices;

    @NotNull
    private final Function5<String, Boolean, Boolean, Integer, Integer, String> mediaAccessibilityProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public HawkeyeMbpImageModelFactoryData(@NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> list, @NotNull Function5<? super String, ? super Boolean, ? super Boolean, ? super Integer, ? super Integer, String> function5) {
        Intrinsics.checkNotNullParameter(list, "mbpDevices");
        Intrinsics.checkNotNullParameter(function5, "mediaAccessibilityProvider");
        this.mbpDevices = list;
        this.mediaAccessibilityProvider = function5;
    }

    @NotNull
    public final List<HawkeyeMbpBaseInfoWithPhysicalDevice> a() {
        return this.mbpDevices;
    }

    @NotNull
    public final Function5<String, Boolean, Boolean, Integer, Integer, String> b() {
        return this.mediaAccessibilityProvider;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMbpImageModelFactoryData)) {
            return false;
        }
        HawkeyeMbpImageModelFactoryData hawkeyeMbpImageModelFactoryData = (HawkeyeMbpImageModelFactoryData) other;
        return Intrinsics.areEqual(this.mbpDevices, hawkeyeMbpImageModelFactoryData.mbpDevices) && Intrinsics.areEqual(this.mediaAccessibilityProvider, hawkeyeMbpImageModelFactoryData.mediaAccessibilityProvider);
    }

    public int hashCode() {
        return (this.mbpDevices.hashCode() * 31) + this.mediaAccessibilityProvider.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeMbpImageModelFactoryData(mbpDevices=" + this.mbpDevices + ", mediaAccessibilityProvider=" + this.mediaAccessibilityProvider + ")";
    }
}
