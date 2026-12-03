package p003b9;

import android.content.Context;
import io.realm.W;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ExperienceShareRoomKey.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0001\fJ?\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lb9/a;", "", "Landroid/content/Context;", "context", "", "lastName", "firstName", "", "hasHonorificTitle", "isTranslatable", "d", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/String;", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: b9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExperienceShareRoomKey.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0071a {
        public static int a(a aVar, OnlineCheckinGroup receiver) {
            C1346t.f(receiver, "$receiver");
            W wAn = receiver.an();
            int i = 0;
            if (wAn == null || !wAn.isEmpty()) {
                Iterator it = wAn.iterator();
                while (it.hasNext()) {
                    if (((OnlineCheckinAssignedMember) it.next()).en() && (i = i + 1) < 0) {
                        C1321q.t();
                    }
                }
            }
            return receiver.Zm() - i;
        }

        public static String b(a aVar, Context context, String str, String str2, boolean z, boolean z2) {
            C1346t.f(context, "context");
            if (str != null && str.length() > 0 && str2 != null && str2.length() > 0) {
                if (z) {
                    if (z2) {
                        String string = context.getString(R.string.label_persons_full_name_with_honorific_title_format, str, str2);
                        C1346t.c(string);
                        return string;
                    }
                    String string2 = context.getString(R.string.label_persons_full_name_with_honorific_title_format_non_translate, str, str2);
                    C1346t.c(string2);
                    return string2;
                }
                if (z2) {
                    String string3 = context.getString(R.string.label_persons_full_name_format, str, str2);
                    C1346t.c(string3);
                    return string3;
                }
                String string4 = context.getString(R.string.label_persons_full_name_format_non_translate, str, str2);
                C1346t.c(string4);
                return string4;
            }
            if (str != null && str.length() > 0) {
                if (!z) {
                    return str;
                }
                if (z2) {
                    String string5 = context.getString(R.string.label_persons_shortend_name_with_honorific_title_format, str);
                    C1346t.c(string5);
                    return string5;
                }
                String string6 = context.getString(R.string.label_persons_shortend_name_with_honorific_title_format_non_translate, str);
                C1346t.c(string6);
                return string6;
            }
            if (str2 != null && str2.length() > 0) {
                if (!z) {
                    return str2;
                }
                if (z2) {
                    String string7 = context.getString(R.string.label_persons_shortend_name_with_honorific_title_format, str2);
                    C1346t.c(string7);
                    return string7;
                }
                String string8 = context.getString(R.string.label_persons_shortend_name_with_honorific_title_format_non_translate, str2);
                C1346t.c(string8);
                return string8;
            }
            String string9 = z2 ? context.getString(R.string.label_experience_share_member_name_placeholder) : context.getString(R.string.label_experience_share_member_name_placeholder_non_translate);
            C1346t.c(string9);
            if (!z) {
                return string9;
            }
            if (z2) {
                String string10 = context.getString(R.string.label_persons_shortend_name_with_honorific_title_format, string9);
                C1346t.c(string10);
                return string10;
            }
            String string11 = context.getString(R.string.label_persons_shortend_name_with_honorific_title_format_non_translate, string9);
            C1346t.c(string11);
            return string11;
        }

        public static /* synthetic */ String c(a aVar, Context context, String str, String str2, boolean z, boolean z2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGuestName");
            }
            if ((i & 8) != 0) {
                z = false;
            }
            boolean z3 = z;
            if ((i & 16) != 0) {
                z2 = true;
            }
            return aVar.d(context, str, str2, z3, z2);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003f A[RETURN] */
        public static b d(a aVar, OnlineCheckinGroup receiver) {
            C1346t.f(receiver, "$receiver");
            if (receiver.Zm() == 0) {
                return null;
            }
            W wAn = receiver.an();
            if (wAn == null || !wAn.isEmpty()) {
                Iterator it = wAn.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((OnlineCheckinAssignedMember) it.next()).en()) {
                        }
                    } else if (receiver.Zm() <= receiver.an().size()) {
                        return null;
                    }
                }
            } else if (receiver.Zm() <= receiver.an().size()) {
                return null;
            }
            return receiver.Zm() > receiver.an().size() ? b.ADD : b.EDIT;
        }
    }

    /* JADX INFO: compiled from: ExperienceShareRoomKey.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lb9/a$b;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum b {
        ADD,
        EDIT;

        private static final /* synthetic */ Ea.a d = Ea.b.a(a());
    }

    String d(Context context, String lastName, String firstName, boolean hasHonorificTitle, boolean isTranslatable);
}
