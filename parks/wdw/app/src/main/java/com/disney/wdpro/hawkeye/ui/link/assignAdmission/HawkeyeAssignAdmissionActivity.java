package com.disney.wdpro.hawkeye.ui.link.assignAdmission;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.hawkeye.ui.di.l;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0003 !\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u000e\u0010\u0004J)\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lny/b;", "<init>", "()V", "", "onPause", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lny/a;", "e", "()Lny/a;", "onBackPressed", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "linkingFlowSubComponent", "Lny/a;", "", "finishFromResult", "Z", "getFinishFromResult", "()Z", "f1", "(Z)V", "Companion", "AssignAdmissionParams", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAssignAdmissionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssignAdmissionActivity.kt\ncom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n808#2,11:138\n1869#2,2:149\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssignAdmissionActivity.kt\ncom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity\n*L\n81#1:138,11\n81#1:149,2\n*E\n"})
public final class HawkeyeAssignAdmissionActivity extends DaggerOptionalFoundationStackActivity implements ny.b {

    @NotNull
    private static final String ASSIGN_ADMISSION_PARAMS_KEY = "ASSIGN_ADMISSIONS_PARAMS";
    private boolean finishFromResult;
    private ny.a linkingFlowSubComponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;", "params", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;)Landroid/content/Intent;", "c", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "b", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "", "ASSIGN_ADMISSION_PARAMS_KEY", "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Intent a(Context context, AssignAdmissionParams params) {
            Intent intent = new Intent(context, (Class<?>) HawkeyeAssignAdmissionActivity.class);
            intent.putExtra(HawkeyeAssignAdmissionActivity.ASSIGN_ADMISSION_PARAMS_KEY, params);
            return intent;
        }

        @NotNull
        public final IntentNavigationEntry b(@NotNull Context context, @NotNull AssignAdmissionParams params) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(a(context, params)).withLoginCheck().withAnimations(params.getFlowType() == b.LINKING ? new com.disney.wdpro.support.anim.g() : new com.disney.wdpro.support.anim.f()).w(com.disney.wdpro.aligator.d.STACK).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        @NotNull
        public final Intent c(@NotNull Context context, @NotNull AssignAdmissionParams params) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Object target = b(context, params).getTarget();
            Intrinsics.checkNotNullExpressionValue(target, "getTarget(...)");
            return (Intent) target;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "", "<init>", "(Ljava/lang/String;I)V", "MANAGE", "LINKING", "MBP_LIST", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        MANAGE,
        LINKING,
        MBP_LIST;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.LINKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.MANAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.MBP_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // ny.b
    @NotNull
    public ny.a e() {
        ny.a aVar = this.linkingFlowSubComponent;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkingFlowSubComponent");
        return null;
    }

    public final void f1(boolean z) {
        this.finishFromResult = z;
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        Iterator it = getSupportFragmentManager().F0().iterator();
        while (it.hasNext()) {
            ((Fragment) it.next()).onActivityResult(requestCode, resultCode, data);
        }
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        List listF0 = getSupportFragmentManager().F0();
        Intrinsics.checkNotNullExpressionValue(listF0, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF0) {
            if (obj instanceof tu.f) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((tu.f) it.next()).onBackPressed();
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        AssignAdmissionParams assignAdmissionParams;
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent != null && (assignAdmissionParams = (AssignAdmissionParams) intent.getParcelableExtra(ASSIGN_ADMISSION_PARAMS_KEY)) != null) {
            ((com.disney.wdpro.commons.d) this).navigator.o(com.disney.wdpro.hawkeye.ui.link.assignAdmission.c.INSTANCE.a(assignAdmissionParams));
        }
        l application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeUiSubComponentProvider");
        this.linkingFlowSubComponent = application.i().e();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() throws NoWhenBranchMatchedException {
        int i;
        AssignAdmissionParams assignAdmissionParams;
        int i2;
        super/*com.disney.wdpro.commons.d*/.onPause();
        if (isFinishing()) {
            Intent intent = getIntent();
            int i3 = 0;
            if (intent == null || (assignAdmissionParams = (AssignAdmissionParams) intent.getParcelableExtra(ASSIGN_ADMISSION_PARAMS_KEY)) == null) {
                i = 0;
            } else {
                if (this.finishFromResult) {
                    int i4 = c.$EnumSwitchMapping$0[assignAdmissionParams.getFlowType().ordinal()];
                    if (i4 == 1) {
                        i2 = tu.g.slide_out_to_left;
                        i3 = tu.g.slide_in_from_right;
                    } else {
                        if (i4 != 2 && i4 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i2 = tu.g.pull_down_to_bottom;
                    }
                } else {
                    int i5 = c.$EnumSwitchMapping$0[assignAdmissionParams.getFlowType().ordinal()];
                    if (i5 == 1) {
                        i2 = tu.g.slide_out_to_right;
                        i3 = tu.g.slide_in_from_left;
                    } else {
                        if (i5 != 2 && i5 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i2 = tu.g.pull_down_to_bottom;
                    }
                }
                i3 = i3;
                i = i2;
            }
            overridePendingTransition(i3, i);
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b(\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b)\u0010\u0019R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;", "Landroid/os/Parcelable;", "", "swid", "productId", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "flowType", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "assignableGuests", "vid", "currentlyAssignedGuestAdmissionId", "", "shouldSkipToCompletionPage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;Ljava/lang/String;Ljava/lang/String;Z)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "d", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "c", "()Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "a", "()Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "g", "b", "Z", "e", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AssignAdmissionParams implements Parcelable {

        @Nullable
        private final HawkeyeAssignableGuestsInfo assignableGuests;

        @Nullable
        private final String currentlyAssignedGuestAdmissionId;

        @NotNull
        private final b flowType;

        @Nullable
        private final String productId;
        private final boolean shouldSkipToCompletionPage;

        @NotNull
        private final String swid;

        @NotNull
        private final String vid;

        @NotNull
        public static final Parcelable.Creator<AssignAdmissionParams> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<AssignAdmissionParams> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AssignAdmissionParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AssignAdmissionParams(parcel.readString(), parcel.readString(), b.valueOf(parcel.readString()), parcel.readParcelable(AssignAdmissionParams.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AssignAdmissionParams[] newArray(int i) {
                return new AssignAdmissionParams[i];
            }
        }

        public AssignAdmissionParams(@NotNull String str, @Nullable String str2, @NotNull b bVar, @Nullable HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo, @NotNull String str3, @Nullable String str4, boolean z) {
            Intrinsics.checkNotNullParameter(str, "swid");
            Intrinsics.checkNotNullParameter(bVar, "flowType");
            Intrinsics.checkNotNullParameter(str3, "vid");
            this.swid = str;
            this.productId = str2;
            this.flowType = bVar;
            this.assignableGuests = hawkeyeAssignableGuestsInfo;
            this.vid = str3;
            this.currentlyAssignedGuestAdmissionId = str4;
            this.shouldSkipToCompletionPage = z;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeAssignableGuestsInfo getAssignableGuests() {
            return this.assignableGuests;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCurrentlyAssignedGuestAdmissionId() {
            return this.currentlyAssignedGuestAdmissionId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final b getFlowType() {
            return this.flowType;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getShouldSkipToCompletionPage() {
            return this.shouldSkipToCompletionPage;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssignAdmissionParams)) {
                return false;
            }
            AssignAdmissionParams assignAdmissionParams = (AssignAdmissionParams) other;
            return Intrinsics.areEqual(this.swid, assignAdmissionParams.swid) && Intrinsics.areEqual(this.productId, assignAdmissionParams.productId) && this.flowType == assignAdmissionParams.flowType && Intrinsics.areEqual(this.assignableGuests, assignAdmissionParams.assignableGuests) && Intrinsics.areEqual(this.vid, assignAdmissionParams.vid) && Intrinsics.areEqual(this.currentlyAssignedGuestAdmissionId, assignAdmissionParams.currentlyAssignedGuestAdmissionId) && this.shouldSkipToCompletionPage == assignAdmissionParams.shouldSkipToCompletionPage;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getVid() {
            return this.vid;
        }

        public int hashCode() {
            int iHashCode = this.swid.hashCode() * 31;
            String str = this.productId;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.flowType.hashCode()) * 31;
            HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo = this.assignableGuests;
            int iHashCode3 = (((iHashCode2 + (hawkeyeAssignableGuestsInfo == null ? 0 : hawkeyeAssignableGuestsInfo.hashCode())) * 31) + this.vid.hashCode()) * 31;
            String str2 = this.currentlyAssignedGuestAdmissionId;
            return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.shouldSkipToCompletionPage);
        }

        @NotNull
        public String toString() {
            return "AssignAdmissionParams(swid=" + this.swid + ", productId=" + this.productId + ", flowType=" + this.flowType + ", assignableGuests=" + this.assignableGuests + ", vid=" + this.vid + ", currentlyAssignedGuestAdmissionId=" + this.currentlyAssignedGuestAdmissionId + ", shouldSkipToCompletionPage=" + this.shouldSkipToCompletionPage + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.swid);
            dest.writeString(this.productId);
            dest.writeString(this.flowType.name());
            dest.writeParcelable(this.assignableGuests, flags);
            dest.writeString(this.vid);
            dest.writeString(this.currentlyAssignedGuestAdmissionId);
            dest.writeInt(this.shouldSkipToCompletionPage ? 1 : 0);
        }

        public /* synthetic */ AssignAdmissionParams(String str, String str2, b bVar, HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, bVar, (i & 8) != 0 ? null : hawkeyeAssignableGuestsInfo, str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? false : z);
        }
    }
}
