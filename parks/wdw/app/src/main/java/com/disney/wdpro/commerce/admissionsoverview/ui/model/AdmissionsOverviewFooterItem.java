package com.disney.wdpro.commerce.admissionsoverview.ui.model;

import com.disney.wdpro.commerce.admissionsoverview.mvp.models.MediaItem;
import com.disney.wdpro.commerce.admissionsoverview.utils.TextUtils;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionsOverviewFooterItem;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/MediaItem;", "mediaItem", "", "link", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/MediaItem;Ljava/lang/String;)V", "", "getViewType", "()I", "imageUrl", "Ljava/lang/String;", "getImageUrl", "()Ljava/lang/String;", CheckoutCouchbaseConstants.TITLE, "getTitle", "alternateText", "getAlternateText", "getLink", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionsOverviewFooterItem implements g {

    @Nullable
    private final String alternateText;

    @Nullable
    private final String imageUrl;

    @Nullable
    private final String link;

    @Nullable
    private final String title;

    public AdmissionsOverviewFooterItem(@NotNull MediaItem mediaItem, @Nullable String str) {
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        TextUtils textUtils = TextUtils.INSTANCE;
        p<String> imageUrl = mediaItem.getImageUrl();
        this.imageUrl = textUtils.getString(imageUrl != null ? (String) imageUrl.h() : null);
        p<String> alternativeText = mediaItem.getAlternativeText();
        this.alternateText = textUtils.getString(alternativeText != null ? (String) alternativeText.h() : null);
        p<String> title = mediaItem.getTitle();
        this.title = textUtils.getString(title != null ? (String) title.h() : null);
        this.link = str;
    }

    @Nullable
    public final String getAlternateText() {
        return this.alternateText;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final String getLink() {
        return this.link;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 24;
    }
}
