package d40;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Ld40/d;", "", "<init>", "()V", "", a.SAMPLE_ID_KEY, "Lcom/disney/wdpro/dash/couchbase/w;", "publicDB", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/dash_secure/e;", "dashSecureConfig", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/dash/util/d;", "cbAuthStorage", "Ld40/a;", "a", "(Ljava/lang/String;Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/m;Lcom/disney/wdpro/dash/dash_secure/e;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/dash/util/d;)Ld40/a;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d {
    public static final int $stable = 0;

    @NotNull
    public static final String COMPLETED_ITEMS_DOC_ID = "%s-cci";

    @NotNull
    public static final String EXPLORE_ITEMS_DOC_ID = "%s-explore-list";

    @NotNull
    public static final String ITEMS_DOC_ID = "%s-items-lookup";

    @NotNull
    public static final String UI_DOC_ID = "%s-checklist-ui";

    @NotNull
    public final a a(@NotNull String sampleId, @NotNull w publicDB, @NotNull com.disney.wdpro.dash.couchbase.m dbManager, @NotNull com.disney.wdpro.dash.dash_secure.e dashSecureConfig, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.dash.util.d cbAuthStorage) {
        Intrinsics.checkNotNullParameter(sampleId, a.SAMPLE_ID_KEY);
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(cbAuthStorage, "cbAuthStorage");
        com.disney.wdpro.dash.couchbase.i iVarF = publicDB.F(com.disney.wdpro.dash.couchbase.i.a.CHECKLIST);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(ITEMS_DOC_ID, Arrays.copyOf(new Object[]{sampleId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Intrinsics.checkNotNull(iVarF);
        com.disney.wdpro.dash.dao.j jVar = new com.disney.wdpro.dash.dao.j(publicDB, str, iVarF, ItemsDto.class, (Function2) null, 16, (DefaultConstructorMarker) null);
        String str2 = String.format(UI_DOC_ID, Arrays.copyOf(new Object[]{sampleId}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        com.disney.wdpro.dash.dao.j jVar2 = new com.disney.wdpro.dash.dao.j(publicDB, str2, iVarF, UiDto.class, (Function2) null, 16, (DefaultConstructorMarker) null);
        String str3 = String.format(EXPLORE_ITEMS_DOC_ID, Arrays.copyOf(new Object[]{sampleId}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        com.disney.wdpro.dash.dao.j jVar3 = new com.disney.wdpro.dash.dao.j(publicDB, str3, iVarF, ExploreListDto.class, (Function2) null, 16, (DefaultConstructorMarker) null);
        com.disney.wdpro.dash.couchbase.i iVarF2 = publicDB.F(com.disney.wdpro.dash.couchbase.i.a.USERDATA);
        String str4 = String.format(COMPLETED_ITEMS_DOC_ID, Arrays.copyOf(new Object[]{sampleId}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        Intrinsics.checkNotNull(iVarF2);
        return new a(sampleId, jVar, jVar2, jVar3, new com.disney.wdpro.park.dashsecure.d(str4, iVarF2, CompletedItemsDto.class, dbManager, dashSecureConfig, authenticationManager, cbAuthStorage));
    }
}
