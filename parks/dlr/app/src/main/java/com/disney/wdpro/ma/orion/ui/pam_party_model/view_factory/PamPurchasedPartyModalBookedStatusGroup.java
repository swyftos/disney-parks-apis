package com.disney.wdpro.ma.orion.ui.pam_party_model.view_factory;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b7\u0018\u00002\u00020\u0001B\u001f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyModalBookedStatusGroup;", "", "guestHeader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "guestAvatars", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getGuestHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getGuestAvatars", "()Ljava/util/List;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PamPurchasedPartyModalBookedStatusGroup {
    public static final int $stable = 8;

    @NotNull
    private final List<MAAssetType> guestAvatars;

    @NotNull
    private final TextWithAccessibility guestHeader;

    public /* synthetic */ PamPurchasedPartyModalBookedStatusGroup(TextWithAccessibility textWithAccessibility, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, list);
    }

    @NotNull
    public List<MAAssetType> getGuestAvatars() {
        return this.guestAvatars;
    }

    @NotNull
    public TextWithAccessibility getGuestHeader() {
        return this.guestHeader;
    }

    private PamPurchasedPartyModalBookedStatusGroup(TextWithAccessibility textWithAccessibility, List<? extends MAAssetType> list) {
        this.guestHeader = textWithAccessibility;
        this.guestAvatars = list;
    }
}
