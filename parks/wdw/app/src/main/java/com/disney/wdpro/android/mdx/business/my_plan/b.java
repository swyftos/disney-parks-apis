package com.disney.wdpro.android.mdx.business.my_plan;

import android.content.Context;
import android.text.TextUtils;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.android.mdx.models.my_plan.PersonalScheduleItem;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.google.common.base.s;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import javax.inject.Inject;
import javax.inject.Singleton;
import oo.m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vk.k;

/* JADX INFO: loaded from: classes32.dex */
@Singleton
@Instrumented
public class b implements a {
    public static final String PERSONAL_SCHEDULE_ITEMS_PATH = "/personal-schedule-items";
    private final AvatarApiClient avatarApiClient;
    private final x client;
    private final j commonsEnvironment;
    private final Context context;
    private final m facilityRepository;
    private final ProfileEnvironment profileEnvironment;

    @Inject
    com.disney.wdpro.commons.x time;

    @Inject
    public b(Context context, x xVar, AvatarApiClient avatarApiClient, j jVar, ProfileEnvironment profileEnvironment, m mVar) {
        this.context = context;
        this.client = xVar;
        this.commonsEnvironment = jVar;
        this.profileEnvironment = profileEnvironment;
        this.avatarApiClient = avatarApiClient;
        this.facilityRepository = mVar;
    }

    private JSONObject p(String str, Date date, Date date2, List<String> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("guests", jSONArray);
        jSONObject.put("primaryGuest", str);
        jSONObject.put("startDateTime", q().format(date));
        jSONObject.put("endDateTime", q().format(date2));
        return jSONObject;
    }

    private SimpleDateFormat q() {
        SimpleDateFormat simpleDateFormatG = this.time.G();
        simpleDateFormatG.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormatG;
    }

    @Override // com.disney.wdpro.android.mdx.business.my_plan.a
    public boolean f(String str, Date date, Date date2, List<String> list, String str2, String str3, String str4, String str5) throws IOException {
        s.s(str);
        s.s(date);
        s.s(date2);
        s.s(list);
        try {
            JSONObject jSONObjectP = p(str, date, date2, list);
            if (str3 == null) {
                str3 = C4Constants.LogDomain.DEFAULT;
            }
            jSONObjectP.put("location", str3);
            jSONObjectP.put("description", str4);
            jSONObjectP.put("name", str5);
            this.client.d(str2, Void.class).b().m().d().p(JSONObjectInstrumentation.toString(jSONObjectP)).i();
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    @Override // com.disney.wdpro.android.mdx.business.my_plan.a
    public boolean i(String str, Date date, Date date2, List<String> list, String str2, String str3) throws IOException {
        e0 e0VarI;
        s.s(str);
        s.s(date);
        s.s(date2);
        s.s(list);
        s.s(str2);
        try {
            JSONObject jSONObjectP = p(str, date, date2, list);
            jSONObjectP.put("enterpriseContentId", str2.split(";")[0]);
            Facility facilityFindWithId = this.facilityRepository.findWithId(str2);
            String type = (facilityFindWithId == null || facilityFindWithId.getType() == null) ? null : facilityFindWithId.getType().getType();
            if (facilityFindWithId != null && facilityFindWithId.getType() != null && !TextUtils.isEmpty(type)) {
                jSONObjectP.put("enterpriseContentType", type);
                if (str3 == null) {
                    str3 = this.profileEnvironment.getGamAssemblyServiceUrl() + PERSONAL_SCHEDULE_ITEMS_PATH;
                } else {
                    try {
                        e0VarI = this.client.c(str3, PersonalScheduleItem.class).b().m().d().i();
                    } catch (IOException | IllegalStateException e) {
                        e.getMessage();
                        e0VarI = null;
                    }
                    try {
                        jSONObjectP.put("enterpriseContentType", ((PersonalScheduleItem) e0VarI.c()).getType().getNonBookableItem().getEnterpriseContentType());
                    } catch (NullPointerException unused) {
                    }
                }
                this.client.d(str3, Void.class).c((List) null).m().d().p(JSONObjectInstrumentation.toString(jSONObjectP)).i();
                return true;
            }
        } catch (JSONException unused2) {
        }
        return false;
    }

    @Override // com.disney.wdpro.android.mdx.business.my_plan.a
    public boolean m(String str) throws IOException {
        this.client.d(this.commonsEnvironment.getServiceBaseUrl(), Void.class).b().f(this.context.getString(k.cancel_reservation_url, str, "wdw")).m().i();
        return true;
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public a noCache() {
        return null;
    }

    @Override // com.disney.wdpro.android.mdx.business.my_plan.a
    public boolean removeItineraryItem(String str) throws IOException {
        this.client.b(str, Void.class).b().i();
        return true;
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public a preload() {
        return null;
    }
}
