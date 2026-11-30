package com.disney.wdpro.reservations_linking_ui.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.support.util.a0;
import com.google.common.base.s;
import com.google.common.base.t;
import com.google.common.base.u;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes26.dex */
public class f {
    public static final String FULL_FACILITY_ID_ENTITY_TYPE = ";entityType=";
    public static final String GUEST = "Guest";
    private static final String LONG_DAY = "EEE";
    private static final String TAG = "f";

    class a implements com.google.common.base.k<Friend, Guest> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Guest apply(Friend friend) {
            return f.k(friend);
        }
    }

    class b implements com.google.common.base.k<Friend, Profile> {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Profile apply(Friend friend) {
            return friend;
        }
    }

    class c implements com.google.common.base.k<Profile, Friend> {
        c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Friend apply(Profile profile) {
            return new Friend(profile);
        }
    }

    class d implements t<Profile> {
        final /* synthetic */ Set val$xids;

        d(Set set) {
            this.val$xids = set;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(Profile profile) {
            if (profile.getXid() != null) {
                return this.val$xids.contains(profile.getXid());
            }
            return false;
        }
    }

    class e implements t<Profile> {
        final /* synthetic */ Set val$xids;

        e(Set set) {
            this.val$xids = set;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(Profile profile) {
            return profile.getXid() == null || !this.val$xids.contains(profile.getXid());
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.util.f$f, reason: collision with other inner class name */
    class C0019f extends ClickableSpan {
        final /* synthetic */ String val$analyticsAction;
        final /* synthetic */ Map.Entry[] val$analyticsContextEntries;
        final /* synthetic */ com.disney.wdpro.analytics.k val$analyticsHelper;
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$phoneNumber;

        C0019f(com.disney.wdpro.analytics.k kVar, String str, Map.Entry[] entryArr, String str2, Context context) {
            this.val$analyticsHelper = kVar;
            this.val$analyticsAction = str;
            this.val$analyticsContextEntries = entryArr;
            this.val$phoneNumber = str2;
            this.val$context = context;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            this.val$analyticsHelper.e(this.val$analyticsAction, this.val$analyticsContextEntries);
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(Uri.parse("tel:" + this.val$phoneNumber));
            this.val$context.startActivity(intent);
        }
    }

    static /* synthetic */ class g {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$service$model$AgeBand;

        static {
            int[] iArr = new int[AgeBand.values().length];
            $SwitchMap$com$disney$wdpro$service$model$AgeBand = iArr;
            try {
                iArr[AgeBand.ADULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$model$AgeBand[AgeBand.CHILD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static boolean a(com.disney.wdpro.reservations_linking_ui.model.e eVar, Friend friend) {
        AgeBand ageBandValueOf;
        try {
            ageBandValueOf = AgeBand.valueOf(eVar.a().toUpperCase());
        } catch (Exception unused) {
            AgeBand ageBand = AgeBand.UNKNOWN;
            StringBuilder sb = new StringBuilder();
            sb.append("Error getting AgeBand. AgeGroup: ");
            sb.append(eVar.a().toUpperCase());
            ageBandValueOf = ageBand;
        }
        int i = g.$SwitchMap$com$disney$wdpro$service$model$AgeBand[ageBandValueOf.ordinal()];
        if (i == 1) {
            return friend.isAdult();
        }
        if (i != 2) {
            return true;
        }
        return friend.isChild();
    }

    public static String b(String str, String str2) {
        return com.google.common.base.l.k(m60.a.EMPTY_VALUE_NOTIFICATIONS_PREF).g(str, str2, new Object[0]);
    }

    public static List<Friend> c(int i, int i2) {
        ArrayList arrayListI = q1.i();
        int i3 = i2 - i;
        for (int i4 = 1; i4 <= i; i4++) {
            Friend friend = new Friend();
            friend.setFirstName("Guest");
            friend.setLastName(String.valueOf(i3 + i4));
            arrayListI.add(friend);
        }
        return arrayListI;
    }

    public static <T> T d(T... tArr) {
        for (T t : tArr) {
            if (t != null) {
                return t;
            }
        }
        return null;
    }

    public static List<Profile> e(List<Profile> list, Set<String> set) {
        return g0.q(q1.j(list)).k(new d(set)).u();
    }

    public static List<Profile> f(List<Profile> list, Set<String> set) {
        return g0.q(q1.j(list)).k(new e(set)).u();
    }

    public static String g(Context context, x xVar, com.disney.wdpro.commons.i18n.a aVar, Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(LONG_DAY, aVar.b());
        simpleDateFormat.setTimeZone(xVar.F());
        return a0.b(date, simpleDateFormat, context, xVar);
    }

    public static void h(TextView textView, String str, String str2, com.disney.wdpro.analytics.k kVar, Context context, String str3, Map.Entry<String, String>... entryArr) {
        int iIndexOf = str.indexOf(str2);
        int length = str2.length() + iIndexOf;
        if (iIndexOf >= 0) {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new C0019f(kVar, str3, entryArr, str2, context), iIndexOf, length, 33);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public static String i(String str) {
        s.t(str, "Facility Id is required and cannot be null");
        return str.substring(0, str.indexOf(59));
    }

    public static String j(String str, Facility.FacilityDataType facilityDataType) {
        if (str != null && str.contains("facility-service")) {
            List<String> pathSegments = Uri.parse(str).getPathSegments();
            if (pathSegments.size() > 2) {
                String str2 = pathSegments.get(pathSegments.size() - 1);
                if (TextUtils.isDigitsOnly(str2)) {
                    return str2 + ";entityType=" + facilityDataType.getType();
                }
            }
        }
        return "";
    }

    public static Guest k(Friend friend) {
        Guest.Builder builder = new Guest.Builder();
        if (friend == null) {
            return builder.build();
        }
        builder.swid(friend.getSwid());
        builder.guid(friend.getGuid());
        builder.firstName(friend.getFirstName());
        builder.lastName(friend.getLastName());
        builder.age(friend.getAge());
        return builder.build();
    }

    public static List<Guest> l(List<Friend> list) {
        return q1.j(g0.q(list).y(new a()));
    }

    public static List<Profile> m(List<Friend> list) {
        return g0.q(list).y(new b()).k(u.j()).u();
    }

    public static List<Friend> n(List<Profile> list) {
        return q1.j(g0.q(list).y(new c()));
    }
}
