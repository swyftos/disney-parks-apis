package com.disney.wdpro.dash.couchbase;

import com.disney.wdpro.dash.g;
import com.disney.wdpro.park.model.About;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.disney.wdpro.park.util.g, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "couchBaseChannel", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/park/model/About;", "a", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)Lcom/disney/wdpro/dash/g;", "", "HELP_DOCUMENT_ID", "Ljava/lang/String;", "park-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class w {

    @NotNull
    private static final String HELP_DOCUMENT_ID = "help";

    @NotNull
    public static final g<About> a(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "<this>");
        Intrinsics.checkNotNullParameter(iVar, "couchBaseChannel");
        g<About> document = wVar.getDocument(wVar.getDocumentMetaId(HELP_DOCUMENT_ID, iVar), About.class, (b0) null);
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return document;
    }
}
