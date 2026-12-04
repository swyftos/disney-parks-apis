package p029k9;

import Ka.a;
import Ka.l;
import L8.Y;
import U7.C1940p;
import Z8.e;
import android.content.Context;
import androidx.fragment.app.Fragment;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.ExperienceShareActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p079za.G;

/* JADX INFO: compiled from: OnlineCheckInGroupInterface.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \n2\u00020\u0001:\u0001\u000bJ/\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lk9/x;", "", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "Ljava/util/Date;", "checkInDate", "checkOutDate", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroupMember;", "r", "(Ljava/util/List;Ljava/util/Date;Ljava/util/Date;)Ljava/util/List;", "g0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface x {

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: k9.x$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OnlineCheckInGroupInterface.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lk9/x$a;", "", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "Ljava/util/Date;", "selectedDate", "Lza/G;", "d", "(Landroidx/fragment/app/Fragment;Ljava/util/Date;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(final Fragment fragment, final Date selectedDate) {
            Y yB = Y.INSTANCE.b(new l() { // from class: k9.v
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return x.Companion.e(fragment, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: k9.w
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return x.Companion.f(fragment, selectedDate, (String) obj);
                }
            });
            yB.N(fragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G e(Fragment fragment, Y.a build) {
            C1346t.f(build, "$this$build");
            build.i(fragment.getString(R.string.label_online_check_in_create_party_group_dialog_title));
            build.f(fragment.getString(R.string.label_online_check_in_create_party_group_dialog_message));
            build.g(8388611);
            String string = fragment.getString(R.string.label_online_check_in_create_party_group_dialog_button_message);
            C1346t.e(string, "getString(...)");
            build.a(string, Y.b.PRIMARY);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G f(Fragment fragment, Date date, String it) {
            C1346t.f(it, "it");
            ExperienceShareActivity.Companion companion = ExperienceShareActivity.INSTANCE;
            Context contextRequireContext = fragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            fragment.startActivity(companion.a(contextRequireContext, e.GROUP_MEMBER_LIST, date, n.c.b));
            return G.a;
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInGroupInterface.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b {
        public static boolean c(x xVar, OnlineCheckinGroup receiver) {
            C1346t.f(receiver, "$receiver");
            return receiver.Zm() > 0;
        }

        public static a<G> d(x xVar, final Fragment fragment, List<? extends PartyGroup> partyGroups, final SmartKeyRealmObject smartKey, final Date date, boolean z) {
            C1346t.f(fragment, "fragment");
            C1346t.f(partyGroups, "partyGroups");
            C1346t.f(smartKey, "smartKey");
            return (!z && xVar.r(partyGroups, smartKey.cn(), smartKey.dn()).isEmpty()) ? new a() { // from class: k9.z
                @Override // Ka.a
                public final Object invoke() {
                    return x.b.f(fragment, date);
                }
            } : new a() { // from class: k9.y
                @Override // Ka.a
                public final Object invoke() {
                    return x.b.e(fragment, smartKey);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G e(Fragment fragment, SmartKeyRealmObject smartKeyRealmObject) {
            ExperienceShareActivity.Companion companion = ExperienceShareActivity.INSTANCE;
            Context contextRequireContext = fragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            fragment.startActivity(companion.b(contextRequireContext, smartKeyRealmObject.getId(), smartKeyRealmObject.L9()));
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G f(Fragment fragment, Date date) {
            Companion companion = x.INSTANCE;
            if (date == null) {
                date = new Date();
            }
            companion.d(fragment, date);
            return G.a;
        }

        public static List<PartyGroupMember> g(x xVar, List<? extends PartyGroup> receiver, Date checkInDate, Date checkOutDate) {
            Object next;
            C1346t.f(receiver, "$receiver");
            C1346t.f(checkInDate, "checkInDate");
            C1346t.f(checkOutDate, "checkOutDate");
            ArrayList arrayList = new ArrayList();
            for (Date date : C1940p.h(checkInDate, checkOutDate)) {
                Iterator<T> it = receiver.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!C1940p.l(((PartyGroup) next).Zm(), date));
                PartyGroup partyGroup = (PartyGroup) next;
                W wBn = partyGroup != null ? partyGroup.bn() : null;
                if (wBn != null) {
                    arrayList.addAll(wBn);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (hashSet.add(((PartyGroupMember) obj).hn())) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }

        public static boolean h(x xVar, OnlineCheckinGroup receiver) {
            int i;
            C1346t.f(receiver, "$receiver");
            int iZm = receiver.Zm();
            W wAn = receiver.an();
            if (wAn == null || !wAn.isEmpty()) {
                Iterator it = wAn.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((OnlineCheckinAssignedMember) it.next()).en() && (i = i + 1) < 0) {
                        C1321q.t();
                    }
                }
            } else {
                i = 0;
            }
            return iZm <= i;
        }
    }

    List<PartyGroupMember> r(List<? extends PartyGroup> list, Date date, Date date2);
}
