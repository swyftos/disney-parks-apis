package com.go.disney.disneycruise.onboard.model.minorpermission;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.ContentModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrivacyDisclosure.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyDisclosure;", "", "content", "Lcom/go/disney/disneycruise/common/model/ContentModel;", "contentAccessibility", "ctas", "", "", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "<init>", "(Lcom/go/disney/disneycruise/common/model/ContentModel;Lcom/go/disney/disneycruise/common/model/ContentModel;Ljava/util/Map;)V", "getContent", "()Lcom/go/disney/disneycruise/common/model/ContentModel;", "getContentAccessibility", "getCtas", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PrivacyDisclosure {
    private final ContentModel content;
    private final ContentModel contentAccessibility;
    private final Map<String, AssemblyButtonModel> ctas;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrivacyDisclosure copy$default(PrivacyDisclosure privacyDisclosure, ContentModel contentModel, ContentModel contentModel2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            contentModel = privacyDisclosure.content;
        }
        if ((i & 2) != 0) {
            contentModel2 = privacyDisclosure.contentAccessibility;
        }
        if ((i & 4) != 0) {
            map = privacyDisclosure.ctas;
        }
        return privacyDisclosure.copy(contentModel, contentModel2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentModel getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final Map<String, AssemblyButtonModel> component3() {
        return this.ctas;
    }

    public final PrivacyDisclosure copy(ContentModel content, ContentModel contentAccessibility, Map<String, AssemblyButtonModel> ctas) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(contentAccessibility, "contentAccessibility");
        return new PrivacyDisclosure(content, contentAccessibility, ctas);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivacyDisclosure)) {
            return false;
        }
        PrivacyDisclosure privacyDisclosure = (PrivacyDisclosure) other;
        return Intrinsics.areEqual(this.content, privacyDisclosure.content) && Intrinsics.areEqual(this.contentAccessibility, privacyDisclosure.contentAccessibility) && Intrinsics.areEqual(this.ctas, privacyDisclosure.ctas);
    }

    public int hashCode() {
        int iHashCode = ((this.content.hashCode() * 31) + this.contentAccessibility.hashCode()) * 31;
        Map<String, AssemblyButtonModel> map = this.ctas;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        return "PrivacyDisclosure(content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", ctas=" + this.ctas + ")";
    }

    public PrivacyDisclosure(ContentModel contentModel, ContentModel contentModel2, Map<String, AssemblyButtonModel> map) {
        Intrinsics.checkNotNullParameter(contentModel, "content");
        Intrinsics.checkNotNullParameter(contentModel2, "contentAccessibility");
        this.content = contentModel;
        this.contentAccessibility = contentModel2;
        this.ctas = map;
    }

    public /* synthetic */ PrivacyDisclosure(ContentModel contentModel, ContentModel contentModel2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(contentModel, contentModel2, (i & 4) != 0 ? null : map);
    }

    public final ContentModel getContent() {
        return this.content;
    }

    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final Map<String, AssemblyButtonModel> getCtas() {
        return this.ctas;
    }
}
