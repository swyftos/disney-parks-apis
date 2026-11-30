package com.disney.wdpro.ma.support.choose_party.accessibility.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/accessibility/model/MAAccessibilityGuest;", OppStringUtils.EMPTY_STRING, "id", OppStringUtils.EMPTY_STRING, "getId", "()Ljava/lang/String;", "text", "getText", "isSelected", OppStringUtils.EMPTY_STRING, "()Z", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAAccessibilityGuest {
    @Nullable
    String getId();

    @NotNull
    String getText();

    boolean isSelected();
}
