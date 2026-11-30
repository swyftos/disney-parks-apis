package com.disney.wdpro.ma.orion.cms.dynamicdata.hub;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.hub.raw.HubContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.fields.MACMSFieldRetriever;
import com.disney.wdpro.ma.support.couchbase.fields.MACMSFieldRetrieverKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/OrionHubScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/raw/HubContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/OrionHubScreenContent;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "input", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/raw/HubContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/OrionHubScreenContent;", "Lcom/disney/wdpro/analytics/o;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionHubScreenContentMapper implements ModelMapper<HubContent, OrionHubScreenContent> {

    @NotNull
    private final o crashHelper;

    @Inject
    public OrionHubScreenContentMapper(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionHubScreenContent map$lambda$0(final HubContent hubContent, MACMSFieldRetriever mACMSFieldRetriever) {
        Intrinsics.checkNotNullParameter(mACMSFieldRetriever, "$this$guardRetrieval");
        String str = (String) mACMSFieldRetriever.getOrRecordMissingField(new PropertyReference0Impl(hubContent) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.hub.OrionHubScreenContentMapper$map$1$title$1
            public Object get() {
                return ((HubContent) ((CallableReference) this).receiver).getTitle();
            }
        });
        if (str == null) {
            str = "";
        }
        String str2 = (String) mACMSFieldRetriever.getOrRecordMissingField(new PropertyReference0Impl(hubContent) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.hub.OrionHubScreenContentMapper$map$1$tipBoardTabLabel$1
            public Object get() {
                return ((HubContent) ((CallableReference) this).receiver).getTipBoardTabLabel();
            }
        });
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) mACMSFieldRetriever.getOrRecordMissingField(new PropertyReference0Impl(hubContent) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.hub.OrionHubScreenContentMapper$map$1$tipBoardTabLabelAccessibility$1
            public Object get() {
                return ((HubContent) ((CallableReference) this).receiver).getTipBoardTabLabelAccessibility();
            }
        });
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) mACMSFieldRetriever.getOrRecordMissingField(new PropertyReference0Impl(hubContent) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.hub.OrionHubScreenContentMapper$map$1$myScheduleTabLabel$1
            public Object get() {
                return ((HubContent) ((CallableReference) this).receiver).getMyScheduleTabLabel();
            }
        });
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) mACMSFieldRetriever.getOrRecordMissingField(new PropertyReference0Impl(hubContent) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.hub.OrionHubScreenContentMapper$map$1$myScheduleTabLabelAccessibility$1
            public Object get() {
                return ((HubContent) ((CallableReference) this).receiver).getMyScheduleTabLabelAccessibility();
            }
        });
        String str6 = str5 != null ? str5 : "";
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(str, (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        return new OrionHubScreenContent(textWithAccessibility, companion.toAccessibilityText(str2, str3), companion.toAccessibilityText(str4, str6));
    }

    @NotNull
    public OrionHubScreenContent map(@NotNull final HubContent input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return (OrionHubScreenContent) MACMSFieldRetrieverKt.guardRetrieval(this, this.crashHelper, new Function1() { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.hub.a
            public final Object invoke(Object obj) {
                return OrionHubScreenContentMapper.map$lambda$0(input, (MACMSFieldRetriever) obj);
            }
        });
    }
}
