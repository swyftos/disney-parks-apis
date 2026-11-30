package com.disney.wdpro.hawkeye.ui.link.assignGuest;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 #2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002$\u001aB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0005J)\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/a;", "Lzx/b;", "<init>", "()V", "", "X", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "overlapToolbar", "finish", "f", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lzx/a;", "a", "()Lzx/a;", "exitAnimation", "I", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestActivity$AssignGuestParams;", "assignGuestParams", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestActivity$AssignGuestParams;", "linkingFlowSubComponent", "Lzx/a;", "Companion", "AssignGuestParams", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAssignGuestActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssignGuestActivity.kt\ncom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n808#2,11:126\n1869#2,2:137\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssignGuestActivity.kt\ncom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestActivity\n*L\n57#1:126,11\n57#1:137,2\n*E\n"})
public final class HawkeyeAssignGuestActivity extends DaggerOptionalFoundationStackActivity implements a, zx.b {

    @NotNull
    private static final String ASSIGN_GUEST_PARAMS_KEY = "ASSIGN_GUEST_PARAMS";

    @NotNull
    public static final String ERROR_RESORT = "Error";

    @NotNull
    public static final String ERROR_RESORT_MESSAGE_MB = "Something went wrong while linking MB";

    @NotNull
    public static final String ERROR_RESORT_MESSAGE_MB_PLUS = "Something went wrong while linking MB+";

    @NotNull
    public static final String LINK_MB = "com.disney.wdpro.LINK_MB";

    @Nullable
    private AssignGuestParams assignGuestParams;
    private int exitAnimation = gu.g.slide_out_to_left;
    private zx.a linkingFlowSubComponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignGuest.HawkeyeAssignGuestActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestActivity$AssignGuestParams;", "params", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestActivity$AssignGuestParams;)Landroid/content/Intent;", "", "ASSIGN_GUEST_PARAMS_KEY", "Ljava/lang/String;", "LINK_MB", "ERROR_RESORT", "ERROR_RESORT_MESSAGE_MB_PLUS", "ERROR_RESORT_MESSAGE_MB", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull AssignGuestParams params) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intent intent = new Intent(context, (Class<?>) HawkeyeAssignGuestActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.putExtra(HawkeyeAssignGuestActivity.ASSIGN_GUEST_PARAMS_KEY, params);
            return intent;
        }

        private Companion() {
        }
    }

    private final boolean X() {
        List<String> listD;
        AssignGuestParams assignGuestParams = this.assignGuestParams;
        return (assignGuestParams == null || (listD = assignGuestParams.d()) == null || !(listD.isEmpty() ^ true)) ? false : true;
    }

    @Override // zx.b
    @NotNull
    public zx.a a() {
        zx.a aVar = this.linkingFlowSubComponent;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkingFlowSubComponent");
        return null;
    }

    @Override // com.disney.wdpro.hawkeye.ui.link.assignGuest.a
    public void f() {
        this.exitAnimation = gu.g.do_nothing;
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        boolean zX = X();
        super/*com.disney.wdpro.support.activities.f*/.finish();
        if (zX) {
            overridePendingTransition(gu.g.fade_in, gu.g.fade_out);
        } else {
            overridePendingTransition(gu.g.slide_in_from_right, this.exitAnimation);
        }
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        Iterator it = getSupportFragmentManager().E0().iterator();
        while (it.hasNext()) {
            ((Fragment) it.next()).onActivityResult(requestCode, resultCode, data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        List listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE0) {
            if (obj instanceof gu.f) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((gu.f) it.next()).onBackPressed();
        }
        if (X()) {
            Intent intent = new Intent(LINK_MB);
            intent.putExtra(ERROR_RESORT, ERROR_RESORT_MESSAGE_MB_PLUS);
            d6.a.b(this).d(intent);
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        AssignGuestParams assignGuestParams;
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        com.disney.wdpro.hawkeye.ui.di.l application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeUiSubComponentProvider");
        this.linkingFlowSubComponent = application.h().a();
        Bundle extras = getIntent().getExtras();
        Object obj = extras != null ? extras.get(ASSIGN_GUEST_PARAMS_KEY) : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.link.assignGuest.HawkeyeAssignGuestActivity.AssignGuestParams");
        this.assignGuestParams = (AssignGuestParams) obj;
        if (X()) {
            overridePendingTransition(gu.g.fade_in, gu.g.fade_out);
        } else {
            overridePendingTransition(gu.g.slide_in_from_right, gu.g.slide_out_to_left);
        }
        Intent intent = getIntent();
        if (intent == null || (assignGuestParams = (AssignGuestParams) intent.getParcelableExtra(ASSIGN_GUEST_PARAMS_KEY)) == null) {
            return;
        }
        navigate("", f.INSTANCE.a(assignGuestParams));
    }

    public boolean overlapToolbar() {
        return true;
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\u0015R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/HawkeyeAssignGuestActivity$AssignGuestParams;", "Landroid/os/Parcelable;", "", "swid", "vid", "displayVid", hy.c.PRODUCT_ID, "", "xid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSwid", "c", "a", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AssignGuestParams implements Parcelable {

        @NotNull
        private final String displayVid;

        @NotNull
        private final String productId;

        @NotNull
        private final String swid;

        @NotNull
        private final String vid;

        @NotNull
        private final List<String> xid;

        @NotNull
        public static final Parcelable.Creator<AssignGuestParams> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<AssignGuestParams> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AssignGuestParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AssignGuestParams(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AssignGuestParams[] newArray(int i) {
                return new AssignGuestParams[i];
            }
        }

        public AssignGuestParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(str, "swid");
            Intrinsics.checkNotNullParameter(str2, "vid");
            Intrinsics.checkNotNullParameter(str3, "displayVid");
            Intrinsics.checkNotNullParameter(str4, hy.c.PRODUCT_ID);
            Intrinsics.checkNotNullParameter(list, "xid");
            this.swid = str;
            this.vid = str2;
            this.displayVid = str3;
            this.productId = str4;
            this.xid = list;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDisplayVid() {
            return this.displayVid;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getVid() {
            return this.vid;
        }

        @NotNull
        public final List<String> d() {
            return this.xid;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssignGuestParams)) {
                return false;
            }
            AssignGuestParams assignGuestParams = (AssignGuestParams) other;
            return Intrinsics.areEqual(this.swid, assignGuestParams.swid) && Intrinsics.areEqual(this.vid, assignGuestParams.vid) && Intrinsics.areEqual(this.displayVid, assignGuestParams.displayVid) && Intrinsics.areEqual(this.productId, assignGuestParams.productId) && Intrinsics.areEqual(this.xid, assignGuestParams.xid);
        }

        public int hashCode() {
            return (((((((this.swid.hashCode() * 31) + this.vid.hashCode()) * 31) + this.displayVid.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.xid.hashCode();
        }

        @NotNull
        public String toString() {
            return "AssignGuestParams(swid=" + this.swid + ", vid=" + this.vid + ", displayVid=" + this.displayVid + ", productId=" + this.productId + ", xid=" + this.xid + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.swid);
            dest.writeString(this.vid);
            dest.writeString(this.displayVid);
            dest.writeString(this.productId);
            dest.writeStringList(this.xid);
        }

        public /* synthetic */ AssignGuestParams(String str, String str2, String str3, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i & 16) != 0 ? CollectionsKt.emptyList() : list);
        }
    }
}
