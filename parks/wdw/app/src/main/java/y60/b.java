package y60;

import android.text.TextUtils;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.reservations_linking_ui.model.mapper.i;
import com.google.common.collect.q1;
import java.io.IOException;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes26.dex */
@Singleton
public class b implements a {
    private static final String RESERVATION_ID_TYPE = "reservation-id";
    private static final String RESERVATION_ID_TYPE_EXTERNAL = "external-reservation-id";
    private final x client;
    private final com.disney.wdpro.reservations_linking_ui.model.mapper.c diningReservationMapper;
    private final z60.a environment;
    private final i resortReservationMapper;

    @Inject
    public b(x xVar, z60.a aVar, com.disney.wdpro.reservations_linking_ui.model.mapper.c cVar, i iVar) {
        this.client = xVar;
        this.environment = aVar;
        this.diningReservationMapper = cVar;
        this.resortReservationMapper = iVar;
    }

    private String p(String str, String str2, String str3, String str4, String str5, String str6) {
        return "reservation-id-type=" + q(str) + "&reservation-id-value=" + str + "&resort-id=" + str2 + "&arrival-date=" + str3 + "&primary-guest-last-name=" + str4 + "&transactional-guest=" + str5 + "&active-guest=guest/id;xid=" + str6 + "/online-profile";
    }

    private String q(String str) {
        return str.length() > 8 ? RESERVATION_ID_TYPE : RESERVATION_ID_TYPE_EXTERNAL;
    }

    @Override // y60.a
    public com.disney.wdpro.reservations_linking_ui.model.i a(String str, String str2) throws IOException {
        String strQ = q(str2);
        return this.resortReservationMapper.a((x60.d) this.client.c(this.environment.getGamAssemblyServiceUrl(), x60.d.class).c(q1.l(new Integer[]{403})).f("claimable-resort-reservation").u("reservation-id-type", strQ).u("reservation-id-value", str2).u("primary-guest-last-name", str).m().d().y(new h.a()).i().c());
    }

    @Override // y60.a
    public boolean c(String str, String str2, String str3, String str4, Map<String, String> map) throws IOException {
        String str5;
        String str6;
        String str7;
        b bVar;
        if (!TextUtils.isEmpty(str)) {
            str = str.toUpperCase();
        }
        String str8 = str;
        boolean z = false;
        if (!map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (TextUtils.isEmpty(entry.getKey()) || TextUtils.isEmpty(entry.getValue())) {
                    str5 = str2;
                    str6 = str3;
                    str7 = str4;
                    bVar = this;
                } else {
                    b bVar2 = this;
                    str5 = str2;
                    str6 = str3;
                    str7 = str4;
                    bVar = bVar2;
                    bVar.client.d(bVar.environment.getGamAssemblyServiceUrl(), Void.class).b().f("assign-resort-reservation-guest").p(bVar2.p(str8, str5, str6, str7, entry.getKey(), entry.getValue())).n().i();
                    z = true;
                }
                this = bVar;
                str2 = str5;
                str3 = str6;
                str4 = str7;
            }
        }
        return z;
    }

    @Override // y60.a
    public boolean e(String str, String str2, String str3, String str4) throws IOException {
        this.client.d(this.environment.getGamAssemblyServiceUrl(), Void.class).b().f("assign-dining-reservation-guest").m().d().p(String.format("{\"reservation-id-type\":\"dining-reservation-number\",\"primary-guest-phone\":\"\",\"transactional-guest\":\"%s\",\"primary-guest-last-name\":\"%s\",\"reservation-id-value\":\"%s\",\"active-guest\":\"guest/id;xid=%s/profile\"}", str4, str2, str, str3)).i();
        return true;
    }

    @Override // y60.a
    public com.disney.wdpro.reservations_linking_ui.model.f g(String str, String str2) throws IOException {
        return this.diningReservationMapper.a((x60.a) this.client.c(this.environment.getGamAssemblyServiceUrl(), x60.a.class).c(q1.l(new Integer[]{403})).f("claimable-dining-reservation").u("reservation-id-type", "dining-reservation-number").u("reservation-id-value", str2).u("primary-guest-last-name", str).d().y(new h.a()).i().c());
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public a noCache() {
        return null;
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public a preload() {
        return null;
    }
}
