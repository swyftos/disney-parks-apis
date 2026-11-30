package com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.hawkeye.ui.di.l;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "finish", "Lmx/a;", "subcomponent", "Lmx/a;", "Companion", "PhotoPassPopUpParams", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyePhotoPassPopupModalActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePhotoPassPopupModalActivity.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n1#2:60\n808#3,11:61\n1869#3,2:72\n*S KotlinDebug\n*F\n+ 1 HawkeyePhotoPassPopupModalActivity.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity\n*L\n32#1:61,11\n32#1:72,2\n*E\n"})
public final class HawkeyePhotoPassPopupModalActivity extends DaggerOptionalFoundationStackActivity {

    @NotNull
    private static final String PHOTO_PASS_POPUP_PARAMS_KEY = "PHOTO_PASS_POPUP_PARAMS";

    @NotNull
    public static final String PHOTO_PASS_POPUP_RESULT_KEY = "PHOTO_PASS_POPUP_RESULT_KEY";
    private mx.a subcomponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity$PhotoPassPopUpParams;", "Landroid/os/Parcelable;", "", uy.c.EXTERNAL_NUMBER, "<init>", "(Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PhotoPassPopUpParams implements Parcelable {

        @NotNull
        private final String externalNumber;

        @NotNull
        public static final Parcelable.Creator<PhotoPassPopUpParams> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<PhotoPassPopUpParams> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PhotoPassPopUpParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PhotoPassPopUpParams(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PhotoPassPopUpParams[] newArray(int i) {
                return new PhotoPassPopUpParams[i];
            }
        }

        public PhotoPassPopUpParams(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, uy.c.EXTERNAL_NUMBER);
            this.externalNumber = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getExternalNumber() {
            return this.externalNumber;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoPassPopUpParams) && Intrinsics.areEqual(this.externalNumber, ((PhotoPassPopUpParams) other).externalNumber);
        }

        public int hashCode() {
            return this.externalNumber.hashCode();
        }

        @NotNull
        public String toString() {
            return "PhotoPassPopUpParams(externalNumber=" + this.externalNumber + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.externalNumber);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.HawkeyePhotoPassPopupModalActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity$PhotoPassPopUpParams;", "params", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity$PhotoPassPopUpParams;)Landroid/content/Intent;", "", "PHOTO_PASS_POPUP_PARAMS_KEY", "Ljava/lang/String;", HawkeyePhotoPassPopupModalActivity.PHOTO_PASS_POPUP_RESULT_KEY, "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull PhotoPassPopUpParams params) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intent intent = new Intent(context, (Class<?>) HawkeyePhotoPassPopupModalActivity.class);
            intent.putExtra(HawkeyePhotoPassPopupModalActivity.PHOTO_PASS_POPUP_PARAMS_KEY, params);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.disney.wdpro.support.activities.f*/.finish();
        overridePendingTransition(tu.g.do_nothing, tu.g.pull_down_to_bottom);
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
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        PhotoPassPopUpParams photoPassPopUpParams;
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        l application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeUiSubComponentProvider");
        mx.a aVarK = application.i().k();
        aVarK.a(this);
        this.subcomponent = aVarK;
        Intent intent = getIntent();
        if (intent == null || (photoPassPopUpParams = (PhotoPassPopUpParams) intent.getParcelableExtra(PHOTO_PASS_POPUP_PARAMS_KEY)) == null) {
            return;
        }
        ((com.disney.wdpro.commons.d) this).navigator.o(e.INSTANCE.a(photoPassPopUpParams));
    }
}
