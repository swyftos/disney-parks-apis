package o40;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.park.model.LobOffersResponse;
import com.disney.wdpro.park.model.PersonalizationsRequest;
import com.disney.wdpro.park.model.PersonalizationsResponse;
import com.google.common.base.y;
import com.google.gson.JsonSyntaxException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lo40/b;", "", "Lcom/disney/wdpro/httpclient/x;", "oAuthApiClient", "Li40/b;", "environment", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/analytics/a;", "abTestingHelper", "<init>", "(Lcom/disney/wdpro/httpclient/x;Li40/b;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/analytics/a;)V", "", "", "lobOfferIds", "", "params", "Lcom/disney/wdpro/park/model/LobOffersResponse;", "b", "(Ljava/util/List;Ljava/util/Map;)Ljava/util/List;", "Lcom/disney/wdpro/park/model/PersonalizationsRequest;", "personalizationsRequest", "Lcom/disney/wdpro/park/model/PersonalizationsResponse;", "d", "(Lcom/disney/wdpro/park/model/PersonalizationsRequest;)Lcom/disney/wdpro/park/model/PersonalizationsResponse;", "Lcom/disney/wdpro/httpclient/x;", "Li40/b;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/analytics/a;", "Lcom/disney/wdpro/httpclient/h;", "decoder", "Lcom/disney/wdpro/httpclient/h;", "getDecoder", "()Lcom/disney/wdpro/httpclient/h;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLobOffersApiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LobOffersApiClient.kt\ncom/disney/wdpro/park/httpclient/loboffers/LobOffersApiClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1563#2:107\n1634#2,3:108\n*S KotlinDebug\n*F\n+ 1 LobOffersApiClient.kt\ncom/disney/wdpro/park/httpclient/loboffers/LobOffersApiClient\n*L\n40#1:107\n40#1:108,3\n*E\n"})
public final class b {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.analytics.a abTestingHelper;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final h decoder;

    @NotNull
    private final i40.b environment;

    @NotNull
    private final x oAuthApiClient;

    @Inject
    public b(@NotNull x xVar, @NotNull i40.b bVar, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.analytics.a aVar) {
        Intrinsics.checkNotNullParameter(xVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(bVar, "environment");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(aVar, "abTestingHelper");
        this.oAuthApiClient = xVar;
        this.environment = bVar;
        this.authenticationManager = authenticationManager;
        this.abTestingHelper = aVar;
        this.decoder = new h.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Ref.ObjectRef objectRef, CountDownLatch countDownLatch, String str) {
        Intrinsics.checkNotNull(str);
        objectRef.element = str;
        countDownLatch.countDown();
    }

    @NotNull
    public final List<LobOffersResponse> b(@NotNull List<String> lobOfferIds, @NotNull Map<String, String> params) throws InterruptedException {
        Intrinsics.checkNotNullParameter(lobOfferIds, "lobOfferIds");
        Intrinsics.checkNotNullParameter(params, "params");
        List<String> list = lobOfferIds;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            LobOffersResponse lobOffersResponse = null;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            if (str != null) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                this.abTestingHelper.a(str, "", params, new com.disney.wdpro.analytics.a.a() { // from class: o40.a
                    public final void processResponse(String str2) {
                        b.c(objectRef, countDownLatch, str2);
                    }
                });
                countDownLatch.await();
                try {
                    if (y.b((String) objectRef.element)) {
                        Objects.toString(objectRef.element);
                    } else {
                        h hVar = this.decoder;
                        byte[] bytes = ((String) objectRef.element).getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        Object objDecode = hVar.decode(new ByteArrayInputStream(bytes), LobOffersResponse.class);
                        Intrinsics.checkNotNull(objDecode, "null cannot be cast to non-null type com.disney.wdpro.park.model.LobOffersResponse");
                        lobOffersResponse = (LobOffersResponse) objDecode;
                    }
                } catch (JsonSyntaxException unused) {
                    Objects.toString(objectRef.element);
                }
            }
            arrayList.add(lobOffersResponse);
        }
        return (lobOfferIds.size() == 1 && arrayList.get(0) == null) ? CollectionsKt.listOf(new LobOffersResponse[]{null, null}) : arrayList;
    }

    @Nullable
    public final PersonalizationsResponse d(@NotNull PersonalizationsRequest personalizationsRequest) throws IOException {
        e0 e0VarI;
        Intrinsics.checkNotNullParameter(personalizationsRequest, "personalizationsRequest");
        l.d dVarT = this.authenticationManager.isUserAuthenticated() ? x.a.d(this.oAuthApiClient.d(this.environment.D(), PersonalizationsResponse.class), (List) null, 1, (Object) null).p(personalizationsRequest).f("guest-personalizations").y(this.decoder).m().t("Cache-Control", "no-cache, max-age=0") : x.a.g(this.oAuthApiClient.d(this.environment.D(), PersonalizationsResponse.class), (List) null, 1, (Object) null).p(personalizationsRequest).f("personalizations").y(this.decoder).m().t("Cache-Control", "no-cache, max-age=0");
        if (dVarT == null || (e0VarI = dVarT.i()) == null) {
            return null;
        }
        return (PersonalizationsResponse) e0VarI.c();
    }
}
