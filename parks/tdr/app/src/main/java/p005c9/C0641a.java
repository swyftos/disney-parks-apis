package p005c9;

import Ka.l;
import L8.AbstractC0360a;
import U7.J;
import U7.d1;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.q;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p003b9.a;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.j7;
import x7.l7;

/* JADX INFO: renamed from: c9.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExperienceShareRoomKeyUserListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 <2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00050\u00042\u00020\u0006:\u0004:48=B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b+\u0010,J7\u0010.\u001a\u00020\"2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010-\u001a\u00020\u00162\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020\"2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0016\u0010-\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lc9/a;", "Landroidx/recyclerview/widget/q;", "Lc9/a$d;", "Lc9/a$c;", "Lqa/e;", "Lc9/a$e;", "Lb9/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "userAvatarUrl", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;", "reserver", "p", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;)Lc9/a$d;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinAssignedMember;", "onlineCheckInAssignedMembers", "o", "(Ljava/util/List;)Ljava/util/List;", "", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "t", "(Landroid/view/ViewGroup;I)Lc9/a$c;", "holder", "Lza/G;", "r", "(Lc9/a$c;I)V", "", "a", "(I)J", "s", "(Landroid/view/ViewGroup;)Lc9/a$e;", "viewholder", "q", "(Lc9/a$e;I)V", "maxAssignCount", "u", "(Ljava/lang/String;ILjp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;Ljava/util/List;)V", "", "isShowInformation", "v", "(Z)V", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "d", "I", "e", "Z", "f", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0641a extends q<ExperienceShareRoomKeyUserData, c> implements p049qa.e<e>, a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int maxAssignCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isShowInformation;

    /* JADX INFO: renamed from: c9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExperienceShareRoomKeyUserListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"c9/a$a", "Landroidx/recyclerview/widget/h$f;", "Lc9/a$d;", "oldItem", "newItem", "", "e", "(Lc9/a$d;Lc9/a$d;)Z", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0077a extends h.f<ExperienceShareRoomKeyUserData> {
        C0077a() {
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ExperienceShareRoomKeyUserData oldItem, ExperienceShareRoomKeyUserData newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return false;
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(ExperienceShareRoomKeyUserData oldItem, ExperienceShareRoomKeyUserData newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return false;
        }
    }

    /* JADX INFO: renamed from: c9.a$c */
    /* JADX INFO: compiled from: ExperienceShareRoomKeyUserListAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lc9/a$c;", "LL8/a;", "Lx7/j7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Landroid/content/Context;", "context", "Lc9/a$d;", "experienceShareRoomKeyUserData", "Lza/G;", "h", "(Landroid/content/Context;Lc9/a$d;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c extends AbstractC0360a<j7> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ViewGroup parent) {
            super(parent, R.layout.list_item_experience_share_room_key_user);
            C1346t.f(parent, "parent");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(ExperienceShareRoomKeyUserData experienceShareRoomKeyUserData, Context context, j7 bind) {
            C1346t.f(bind, "$this$bind");
            if (experienceShareRoomKeyUserData != null) {
                ImageView imageAvatarIcon = bind.w;
                C1346t.e(imageAvatarIcon, "imageAvatarIcon");
                J.l(imageAvatarIcon, experienceShareRoomKeyUserData.getAvatarUrl(), R.drawable.img_no_avatar_01, null, 4, null);
                bind.y.setText(experienceShareRoomKeyUserData.getName());
                TextView textUserName = bind.y;
                C1346t.e(textUserName, "textUserName");
                d1.c(textUserName, R.style.C1B4);
                TextView textKeyDownloaded = bind.x;
                C1346t.e(textKeyDownloaded, "textKeyDownloaded");
                textKeyDownloaded.setVisibility(experienceShareRoomKeyUserData.getIsKeyDownloaded() ? 0 : 8);
            } else {
                bind.w.setImageResource(R.drawable.img_no_avatar_03);
                bind.y.setText(context.getString(R.string.label_experience_share_room_key_list_user_not_assigned));
                TextView textUserName2 = bind.y;
                C1346t.e(textUserName2, "textUserName");
                d1.c(textUserName2, R.style.C1G3);
                TextView textKeyDownloaded2 = bind.x;
                C1346t.e(textKeyDownloaded2, "textKeyDownloaded");
                textKeyDownloaded2.setVisibility(8);
            }
            return G.a;
        }

        public final void h(final Context context, final ExperienceShareRoomKeyUserData experienceShareRoomKeyUserData) {
            C1346t.f(context, "context");
            e(new l() { // from class: c9.b
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C0641a.c.i(experienceShareRoomKeyUserData, context, (j7) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c9.a$d, reason: from toString */
    /* JADX INFO: compiled from: ExperienceShareRoomKeyUserListAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lc9/a$d;", "", "", "avatarUrl", "name", "", "isKeyDownloaded", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "b", "setName", "c", "Z", "()Z", "setKeyDownloaded", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ExperienceShareRoomKeyUserData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private String avatarUrl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private boolean isKeyDownloaded;

        public ExperienceShareRoomKeyUserData(String str, String name, boolean z) {
            C1346t.f(name, "name");
            this.avatarUrl = str;
            this.name = name;
            this.isKeyDownloaded = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAvatarUrl() {
            return this.avatarUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsKeyDownloaded() {
            return this.isKeyDownloaded;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExperienceShareRoomKeyUserData)) {
                return false;
            }
            ExperienceShareRoomKeyUserData experienceShareRoomKeyUserData = (ExperienceShareRoomKeyUserData) other;
            return C1346t.a(this.avatarUrl, experienceShareRoomKeyUserData.avatarUrl) && C1346t.a(this.name, experienceShareRoomKeyUserData.name) && this.isKeyDownloaded == experienceShareRoomKeyUserData.isKeyDownloaded;
        }

        public int hashCode() {
            String str = this.avatarUrl;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.isKeyDownloaded);
        }

        public String toString() {
            return "ExperienceShareRoomKeyUserData(avatarUrl=" + this.avatarUrl + ", name=" + this.name + ", isKeyDownloaded=" + this.isKeyDownloaded + ")";
        }
    }

    /* JADX INFO: renamed from: c9.a$e */
    /* JADX INFO: compiled from: ExperienceShareRoomKeyUserListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lc9/a$e;", "LL8/a;", "Lx7/l7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "", "isShowInformation", "Lza/G;", "h", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e extends AbstractC0360a<l7> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ViewGroup parent) {
            super(parent, R.layout.list_item_experience_share_room_key_user_header);
            C1346t.f(parent, "parent");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(boolean z, l7 bind) {
            C1346t.f(bind, "$this$bind");
            TextView textInformation = bind.w;
            C1346t.e(textInformation, "textInformation");
            textInformation.setVisibility(z ? 0 : 8);
            return G.a;
        }

        public final void h(final boolean isShowInformation) {
            e(new l() { // from class: c9.c
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C0641a.e.i(isShowInformation, (l7) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c9.a$f */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((OnlineCheckinAssignedMember) t).Zm(), ((OnlineCheckinAssignedMember) t2).Zm());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0641a(Context context) {
        super(new C0077a());
        C1346t.f(context, "context");
        this.context = context;
    }

    private final List<ExperienceShareRoomKeyUserData> o(List<? extends OnlineCheckinAssignedMember> onlineCheckInAssignedMembers) {
        List<OnlineCheckinAssignedMember> listT0 = C1321q.T0(onlineCheckInAssignedMembers, new f());
        ArrayList arrayList = new ArrayList(C1321q.v(listT0, 10));
        for (OnlineCheckinAssignedMember onlineCheckinAssignedMember : listT0) {
            C0641a c0641a = this;
            arrayList.add(new ExperienceShareRoomKeyUserData(onlineCheckinAssignedMember.an(), a.C0071a.c(c0641a, this.context, onlineCheckinAssignedMember.dn(), onlineCheckinAssignedMember.cn(), false, false, 8, null), onlineCheckinAssignedMember.en()));
            this = c0641a;
        }
        return arrayList;
    }

    private final ExperienceShareRoomKeyUserData p(String userAvatarUrl, OnlineCheckinReserver reserver) {
        return new ExperienceShareRoomKeyUserData(userAvatarUrl, a.C0071a.c(this, this.context, reserver.dn(), reserver.bn(), false, false, 8, null), false);
    }

    @Override // p049qa.e
    public long a(int position) {
        return position == 0 ? -1L : 1L;
    }

    @Override // p003b9.a
    public String d(Context context, String str, String str2, boolean z, boolean z2) {
        return a.C0071a.b(this, context, str, str2, z, z2);
    }

    public int getItemCount() {
        return this.maxAssignCount + 1;
    }

    public int getItemViewType(int position) {
        return position == 0 ? 0 : 1;
    }

    @Override // p049qa.e
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void g(e viewholder, int position) {
        C1346t.f(viewholder, "viewholder");
        viewholder.h(this.isShowInformation);
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position) {
        C1346t.f(holder, "holder");
        Context context = this.context;
        List listJ = j();
        C1346t.e(listJ, "getCurrentList(...)");
        holder.h(context, (ExperienceShareRoomKeyUserData) C1321q.o0(listJ, position));
    }

    @Override // p049qa.e
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public e f(ViewGroup parent) {
        C1346t.f(parent, "parent");
        return new e(parent);
    }

    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        return new c(parent);
    }

    public final void u(String userAvatarUrl, int maxAssignCount, OnlineCheckinReserver reserver, List<? extends OnlineCheckinAssignedMember> onlineCheckInAssignedMembers) {
        C1346t.f(onlineCheckInAssignedMembers, "onlineCheckInAssignedMembers");
        if (reserver != null) {
            this.maxAssignCount = maxAssignCount;
            ArrayList arrayList = new ArrayList();
            arrayList.add(p(userAvatarUrl, reserver));
            arrayList.addAll(o(onlineCheckInAssignedMembers));
            m((List) null);
            m(arrayList);
        }
    }

    public final void v(boolean isShowInformation) {
        this.isShowInformation = isShowInformation;
        notifyDataSetChanged();
    }
}
