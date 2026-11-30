package com.disney.wdpro.support.util.glide;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/util/glide/DisneyGlideRequestData;", "", "uri", "requestOptions", "Lcom/bumptech/glide/request/RequestOptions;", "<init>", "(Ljava/lang/Object;Lcom/bumptech/glide/request/RequestOptions;)V", "getUri", "()Ljava/lang/Object;", "getRequestOptions", "()Lcom/bumptech/glide/request/RequestOptions;", "initRequestBuilder", "Lcom/bumptech/glide/RequestBuilder;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DisneyGlideRequestData {
    private final RequestOptions requestOptions;
    private final Object uri;

    /* JADX WARN: Multi-variable type inference failed */
    public DisneyGlideRequestData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public DisneyGlideRequestData(Object obj, RequestOptions requestOptions) {
        this.uri = obj;
        this.requestOptions = requestOptions;
    }

    public /* synthetic */ DisneyGlideRequestData(Object obj, RequestOptions requestOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : requestOptions);
    }

    public static /* synthetic */ DisneyGlideRequestData copy$default(DisneyGlideRequestData disneyGlideRequestData, Object obj, RequestOptions requestOptions, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = disneyGlideRequestData.uri;
        }
        if ((i & 2) != 0) {
            requestOptions = disneyGlideRequestData.requestOptions;
        }
        return disneyGlideRequestData.copy(obj, requestOptions);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    public final DisneyGlideRequestData copy(Object uri, RequestOptions requestOptions) {
        return new DisneyGlideRequestData(uri, requestOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisneyGlideRequestData)) {
            return false;
        }
        DisneyGlideRequestData disneyGlideRequestData = (DisneyGlideRequestData) other;
        return Intrinsics.areEqual(this.uri, disneyGlideRequestData.uri) && Intrinsics.areEqual(this.requestOptions, disneyGlideRequestData.requestOptions);
    }

    public final RequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    public final Object getUri() {
        return this.uri;
    }

    public int hashCode() {
        Object obj = this.uri;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        RequestOptions requestOptions = this.requestOptions;
        return iHashCode + (requestOptions != null ? requestOptions.hashCode() : 0);
    }

    public final RequestBuilder<Drawable> initRequestBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with(context).load(this.uri);
        Intrinsics.checkNotNullExpressionValue(requestBuilderLoad, "load(...)");
        RequestOptions requestOptions = this.requestOptions;
        if (requestOptions == null) {
            return requestBuilderLoad;
        }
        RequestBuilder<Drawable> requestBuilderApply = requestBuilderLoad.apply((BaseRequestOptions<?>) requestOptions);
        Intrinsics.checkNotNullExpressionValue(requestBuilderApply, "apply(...)");
        return requestBuilderApply;
    }

    public String toString() {
        return "DisneyGlideRequestData(uri=" + this.uri + ", requestOptions=" + this.requestOptions + ")";
    }
}
