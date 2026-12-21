package p010a9;

import android.content.Context;
import io.realm.W;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ExperienceShareRoomKey.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0001\fJ?\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"La9/a;", "", "Landroid/content/Context;", "context", "", "lastName", "firstName", "", "hasHonorificTitle", "isTranslatable", "d", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/String;", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: a9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExperienceShareRoomKey.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0175a {
        public static int a(a aVar, OnlineCheckinGroup receiver) {
            C4448t.f(receiver, "$receiver");
            W<OnlineCheckinAssignedMember> wGn = receiver.Gn();
            int i10 = 0;
            if (wGn == null || !wGn.isEmpty()) {
                Iterator<OnlineCheckinAssignedMember> it = wGn.iterator();
                while (it.hasNext()) {
                    if (it.next().Kn() && (i10 = i10 + 1) < 0) {
                        C4423q.t();
                    }
                }
            }
            return receiver.Fn() - i10;
        }

        public static String b(a aVar, Context context, String str, String str2, boolean z10, boolean z11) {
            C4448t.f(context, "context");
            if (str != null && str.length() > 0 && str2 != null && str2.length() > 0) {
                if (z10) {
                    if (z11) {
                        String string = context.getString(R$string.label_persons_full_name_with_honorific_title_format, str, str2);
                        C4448t.c(string);
                        return string;
                    }
                    String string2 = context.getString(R$string.label_persons_full_name_with_honorific_title_format_non_translate, str, str2);
                    C4448t.c(string2);
                    return string2;
                }
                if (z11) {
                    String string3 = context.getString(R$string.label_persons_full_name_format, str, str2);
                    C4448t.c(string3);
                    return string3;
                }
                String string4 = context.getString(R$string.label_persons_full_name_format_non_translate, str, str2);
                C4448t.c(string4);
                return string4;
            }
            if (str != null && str.length() > 0) {
                if (!z10) {
                    return str;
                }
                if (z11) {
                    String string5 = context.getString(R$string.label_persons_shortend_name_with_honorific_title_format, str);
                    C4448t.c(string5);
                    return string5;
                }
                String string6 = context.getString(R$string.label_persons_shortend_name_with_honorific_title_format_non_translate, str);
                C4448t.c(string6);
                return string6;
            }
            if (str2 != null && str2.length() > 0) {
                if (!z10) {
                    return str2;
                }
                if (z11) {
                    String string7 = context.getString(R$string.label_persons_shortend_name_with_honorific_title_format, str2);
                    C4448t.c(string7);
                    return string7;
                }
                String string8 = context.getString(R$string.label_persons_shortend_name_with_honorific_title_format_non_translate, str2);
                C4448t.c(string8);
                return string8;
            }
            String string9 = z11 ? context.getString(R$string.label_experience_share_member_name_placeholder) : context.getString(R$string.label_experience_share_member_name_placeholder_non_translate);
            C4448t.c(string9);
            if (!z10) {
                return string9;
            }
            if (z11) {
                String string10 = context.getString(R$string.label_persons_shortend_name_with_honorific_title_format, string9);
                C4448t.c(string10);
                return string10;
            }
            String string11 = context.getString(R$string.label_persons_shortend_name_with_honorific_title_format_non_translate, string9);
            C4448t.c(string11);
            return string11;
        }

        public static /* synthetic */ String c(a aVar, Context context, String str, String str2, boolean z10, boolean z11, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGuestName");
            }
            if ((i10 & 8) != 0) {
                z10 = false;
            }
            boolean z12 = z10;
            if ((i10 & 16) != 0) {
                z11 = true;
            }
            return aVar.d(context, str, str2, z12, z11);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003f A[RETURN] */
        public static b d(a aVar, OnlineCheckinGroup receiver) {
            C4448t.f(receiver, "$receiver");
            if (receiver.Fn() == 0) {
                return null;
            }
            W<OnlineCheckinAssignedMember> wGn = receiver.Gn();
            if (wGn == null || !wGn.isEmpty()) {
                Iterator<OnlineCheckinAssignedMember> it = wGn.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!it.next().Kn()) {
                        }
                    } else if (receiver.Fn() <= receiver.Gn().size()) {
                        return null;
                    }
                }
            } else if (receiver.Fn() <= receiver.Gn().size()) {
                return null;
            }
            return receiver.Fn() > receiver.Gn().size() ? b.ADD : b.EDIT;
        }
    }

    /* JADX INFO: compiled from: ExperienceShareRoomKey.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"La9/a$b;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum b {
        ADD,
        EDIT;


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ Ea.a f14814d = Ea.b.a(a());
    }

    String d(Context context, String lastName, String firstName, boolean hasHonorificTitle, boolean isTranslatable);
}
