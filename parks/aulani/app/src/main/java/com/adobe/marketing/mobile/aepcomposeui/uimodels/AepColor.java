package com.adobe.marketing.mobile.aepcomposeui.uimodels;

import androidx.compose.ui.graphics.Color;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepColor.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001a\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\u0003HÆ\u0003ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0002\b\u000eJ,\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepColor;", "", MessagingConstants.Inbox.UIKeys.LIGHT, "Landroidx/compose/ui/graphics/Color;", MessagingConstants.Inbox.UIKeys.DARK, "(JLandroidx/compose/ui/graphics/Color;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDark-QN2ZGVo", "()Landroidx/compose/ui/graphics/Color;", "getLight-0d7_KjU", "()J", "J", "component1", "component1-0d7_KjU", "component2", "component2-QN2ZGVo", "copy", "copy-THrllMk", "(JLandroidx/compose/ui/graphics/Color;)Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepColor;", "equals", "", "other", "hashCode", "", "toString", "", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class AepColor {
    public static final int $stable = 0;
    private final Color dark;
    private final long light;

    public /* synthetic */ AepColor(long j, Color color, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, color);
    }

    /* JADX INFO: renamed from: copy-THrllMk$default, reason: not valid java name */
    public static /* synthetic */ AepColor m31copyTHrllMk$default(AepColor aepColor, long j, Color color, int i, Object obj) {
        if ((i & 1) != 0) {
            j = aepColor.light;
        }
        if ((i & 2) != 0) {
            color = aepColor.dark;
        }
        return aepColor.m34copyTHrllMk(j, color);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getLight() {
        return this.light;
    }

    /* JADX INFO: renamed from: component2-QN2ZGVo, reason: not valid java name and from getter */
    public final Color getDark() {
        return this.dark;
    }

    /* JADX INFO: renamed from: copy-THrllMk, reason: not valid java name */
    public final AepColor m34copyTHrllMk(long light, Color dark) {
        return new AepColor(light, dark, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AepColor)) {
            return false;
        }
        AepColor aepColor = (AepColor) other;
        return Color.equals-impl0(this.light, aepColor.light) && Intrinsics.areEqual(this.dark, aepColor.dark);
    }

    public int hashCode() {
        int i = Color.hashCode-impl(this.light) * 31;
        Color color = this.dark;
        return i + (color == null ? 0 : Color.hashCode-impl(color.unbox-impl()));
    }

    public String toString() {
        return "AepColor(light=" + ((Object) Color.toString-impl(this.light)) + ", dark=" + this.dark + ')';
    }

    private AepColor(long j, Color color) {
        this.light = j;
        this.dark = color;
    }

    /* JADX INFO: renamed from: getLight-0d7_KjU, reason: not valid java name */
    public final long m36getLight0d7_KjU() {
        return this.light;
    }

    /* JADX INFO: renamed from: getDark-QN2ZGVo, reason: not valid java name */
    public final Color m35getDarkQN2ZGVo() {
        return this.dark;
    }
}
