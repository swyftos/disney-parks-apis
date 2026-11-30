package u20;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.model.ActionItemWithStringIcon;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lu20/e;", "Ls20/c;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "items", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Ljava/util/List;)V", "", "Lcom/disney/wdpro/commons/adapter/g;", "a", "()Ljava/util/List;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Ljava/util/List;", "getItems", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class e implements s20.c {
    private final AuthenticationManager authenticationManager;
    private final List<ActionItemWithStringIcon> items;

    public e(AuthenticationManager authenticationManager, List<ActionItemWithStringIcon> list) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(list, "items");
        this.authenticationManager = authenticationManager;
        this.items = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c() {
        return 1005;
    }

    @Override // s20.c
    public List<com.disney.wdpro.commons.adapter.g> a() {
        if (!this.authenticationManager.isUserAuthenticated()) {
            return CollectionsKt.emptyList();
        }
        List<com.disney.wdpro.commons.adapter.g> listAsList = Arrays.asList(new com.disney.wdpro.commons.adapter.g() { // from class: u20.d
            public final int getViewType() {
                return e.c();
            }
        });
        Intrinsics.checkNotNullExpressionValue(listAsList, "asList(...)");
        return listAsList;
    }

    @Override // s20.c
    public List<ActionItemWithStringIcon> getItems() {
        return this.items;
    }

    public /* synthetic */ e(AuthenticationManager authenticationManager, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(authenticationManager, (i & 2) != 0 ? new ArrayList() : list);
    }
}
