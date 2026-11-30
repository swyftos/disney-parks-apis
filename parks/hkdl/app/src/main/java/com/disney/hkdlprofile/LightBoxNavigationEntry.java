package com.disney.hkdlprofile;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.hkdlprofile.lightbox.LightBoxCallbacks;
import com.disney.wdpro.aligator.NavigationEntry;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000267B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tJ\u0018\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\b2\u0006\u00102\u001a\u000203H\u0016J\u000e\u00104\u001a\b\u0012\u0002\b\u0003\u0018\u000105H\u0016R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R \u0010\u0019\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R \u0010)\u001a\b\u0012\u0004\u0012\u00020$0#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R \u0010,\u001a\b\u0012\u0004\u0012\u00020$0#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(¨\u00068"}, d2 = {"Lcom/disney/hkdlprofile/LightBoxNavigationEntry;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Lcom/disney/hkdlprofile/LightBoxNavigatorAction;", "builder", "Lcom/disney/hkdlprofile/LightBoxNavigationEntry$Builder;", "<init>", "(Lcom/disney/hkdlprofile/LightBoxNavigationEntry$Builder;)V", "parcelIn", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "stickyEventListenerIds", "", "", "getStickyEventListenerIds", "()Ljava/util/Set;", "setStickyEventListenerIds", "(Ljava/util/Set;)V", "successNavigationEntry", "getSuccessNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "setSuccessNavigationEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "errorNavigationEntry", "getErrorNavigationEntry", "setErrorNavigationEntry", "cancelNavigationEntry", "getCancelNavigationEntry", "setCancelNavigationEntry", "callbacks", "Lcom/disney/hkdlprofile/lightbox/LightBoxCallbacks;", "getCallbacks", "()Lcom/disney/hkdlprofile/lightbox/LightBoxCallbacks;", "setCallbacks", "(Lcom/disney/hkdlprofile/lightbox/LightBoxCallbacks;)V", "successCallback", "Lkotlin/Function0;", "", "getSuccessCallback", "()Lkotlin/jvm/functions/Function0;", "setSuccessCallback", "(Lkotlin/jvm/functions/Function0;)V", "errorCallback", "getErrorCallback", "setErrorCallback", "cancelCallback", "getCancelCallback", "setCancelCallback", "writeToParcel", "", "dest", "flags", "", "getInternalTargetClass", "Ljava/lang/Class;", "Companion", "Builder", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LightBoxNavigationEntry extends NavigationEntry<LightBoxNavigatorAction> {
    public static final String CALLBACKS = "LightBoxCallbacks";
    public static final String CANCEL_NAVIGATION_ENTRY = "CancelNavigationEntry";
    public static final String ERROR_NAVIGATION_ENTRY = "ErrorNavigationEntry";
    public static final String SUCCESS_NAVIGATION_ENTRY = "SuccessNavigationEntry";
    public LightBoxCallbacks callbacks;
    private Function0<Boolean> cancelCallback;
    private NavigationEntry<?> cancelNavigationEntry;
    private Function0<Boolean> errorCallback;
    private NavigationEntry<?> errorNavigationEntry;
    private Set<String> stickyEventListenerIds;
    private Function0<Boolean> successCallback;
    private NavigationEntry<?> successNavigationEntry;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    public static final Parcelable.Creator<LightBoxNavigationEntry> CREATOR = new Parcelable.Creator<LightBoxNavigationEntry>() { // from class: com.disney.hkdlprofile.LightBoxNavigationEntry$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LightBoxNavigationEntry createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LightBoxNavigationEntry(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LightBoxNavigationEntry[] newArray(int size) {
            return new LightBoxNavigationEntry[size];
        }
    };

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b \n\u0002\u0010\u0001\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\t\u001a\u00020\u0000H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012¢\u0006\u0004\b\u0017\u0010\u0015J\u001b\u0010\u001b\u001a\u00020\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001e\u0010\u001cJ\u001b\u0010 \u001a\u00020\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b \u0010\u001cJ\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$R(\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0%8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u00102\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010-\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R(\u00105\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u0010-\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u00108\u001a\u0004\b=\u0010:\"\u0004\b>\u0010<R*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u00108\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<R\"\u0010\"\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010G\u001a\u0004\u0018\u00010F8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lcom/disney/hkdlprofile/LightBoxNavigationEntry$Builder;", "Lcom/disney/wdpro/aligator/NavigationEntry$a;", "Lcom/disney/hkdlprofile/LightBoxNavigatorAction;", "navigationAction", "<init>", "(Lcom/disney/hkdlprofile/LightBoxNavigatorAction;)V", "Lcom/disney/wdpro/aligator/c;", "navigator", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/hkdlprofile/LightBoxNavigatorAction;)V", "self", "()Lcom/disney/hkdlprofile/LightBoxNavigationEntry$Builder;", "Lcom/disney/hkdlprofile/LightBoxNavigationEntry;", "build", "()Lcom/disney/hkdlprofile/LightBoxNavigationEntry;", "", "stickyEventListenerId", "withStickyEventListenerId", "(Ljava/lang/String;)Lcom/disney/hkdlprofile/LightBoxNavigationEntry$Builder;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "withSuccessNavigationEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)Lcom/disney/hkdlprofile/LightBoxNavigationEntry$Builder;", "withErrorNavigationEntry", "withCancelNavigationEntry", "Lkotlin/Function0;", "", "successCallback", "withSuccessCallback", "(Lkotlin/jvm/functions/Function0;)Lcom/disney/hkdlprofile/LightBoxNavigationEntry$Builder;", "errorCallback", "withErrorCallback", "cancelCallback", "withCancelCallback", "Lcom/disney/hkdlprofile/lightbox/LightBoxCallbacks;", "callbacks", "withCallbacks", "(Lcom/disney/hkdlprofile/lightbox/LightBoxCallbacks;)Lcom/disney/hkdlprofile/LightBoxNavigationEntry$Builder;", "", "stickyEventListenerIds", "Ljava/util/Set;", "getStickyEventListenerIds$hkdlprofile_release", "()Ljava/util/Set;", "setStickyEventListenerIds$hkdlprofile_release", "(Ljava/util/Set;)V", "successNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getSuccessNavigationEntry$hkdlprofile_release", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "setSuccessNavigationEntry$hkdlprofile_release", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "errorNavigationEntry", "getErrorNavigationEntry$hkdlprofile_release", "setErrorNavigationEntry$hkdlprofile_release", "cancelNavigationEntry", "getCancelNavigationEntry$hkdlprofile_release", "setCancelNavigationEntry$hkdlprofile_release", "Lkotlin/jvm/functions/Function0;", "getSuccessCallback$hkdlprofile_release", "()Lkotlin/jvm/functions/Function0;", "setSuccessCallback$hkdlprofile_release", "(Lkotlin/jvm/functions/Function0;)V", "getErrorCallback$hkdlprofile_release", "setErrorCallback$hkdlprofile_release", "getCancelCallback$hkdlprofile_release", "setCancelCallback$hkdlprofile_release", "Lcom/disney/hkdlprofile/lightbox/LightBoxCallbacks;", "getCallbacks$hkdlprofile_release", "()Lcom/disney/hkdlprofile/lightbox/LightBoxCallbacks;", "setCallbacks$hkdlprofile_release", "(Lcom/disney/hkdlprofile/lightbox/LightBoxCallbacks;)V", "", "internalNavigationAction", "Ljava/lang/Void;", "getInternalNavigationAction$hkdlprofile_release", "()Ljava/lang/Void;", "setInternalNavigationAction$hkdlprofile_release", "(Ljava/lang/Void;)V", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder extends NavigationEntry.a<Builder, LightBoxNavigatorAction> {
        private LightBoxCallbacks callbacks;
        private Function0<Boolean> cancelCallback;
        private NavigationEntry<?> cancelNavigationEntry;
        private Function0<Boolean> errorCallback;
        private NavigationEntry<?> errorNavigationEntry;
        private Void internalNavigationAction;
        private Set<String> stickyEventListenerIds;
        private Function0<Boolean> successCallback;
        private NavigationEntry<?> successNavigationEntry;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(LightBoxNavigatorAction lightBoxNavigatorAction) {
            this(null, lightBoxNavigatorAction);
            Intrinsics.checkNotNullParameter(lightBoxNavigatorAction, "navigationAction");
        }

        /* JADX INFO: renamed from: getCallbacks$hkdlprofile_release, reason: from getter */
        public final LightBoxCallbacks getCallbacks() {
            return this.callbacks;
        }

        public final Function0<Boolean> getCancelCallback$hkdlprofile_release() {
            return this.cancelCallback;
        }

        public final NavigationEntry<?> getCancelNavigationEntry$hkdlprofile_release() {
            return this.cancelNavigationEntry;
        }

        public final Function0<Boolean> getErrorCallback$hkdlprofile_release() {
            return this.errorCallback;
        }

        public final NavigationEntry<?> getErrorNavigationEntry$hkdlprofile_release() {
            return this.errorNavigationEntry;
        }

        /* JADX INFO: renamed from: getInternalNavigationAction$hkdlprofile_release, reason: from getter */
        public final Void getInternalNavigationAction() {
            return this.internalNavigationAction;
        }

        public final Set<String> getStickyEventListenerIds$hkdlprofile_release() {
            return this.stickyEventListenerIds;
        }

        public final Function0<Boolean> getSuccessCallback$hkdlprofile_release() {
            return this.successCallback;
        }

        public final NavigationEntry<?> getSuccessNavigationEntry$hkdlprofile_release() {
            return this.successNavigationEntry;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.aligator.NavigationEntry.a
        public Builder self() {
            return this;
        }

        public final void setCallbacks$hkdlprofile_release(LightBoxCallbacks lightBoxCallbacks) {
            Intrinsics.checkNotNullParameter(lightBoxCallbacks, "<set-?>");
            this.callbacks = lightBoxCallbacks;
        }

        public final void setCancelCallback$hkdlprofile_release(Function0<Boolean> function0) {
            this.cancelCallback = function0;
        }

        public final void setCancelNavigationEntry$hkdlprofile_release(NavigationEntry<?> navigationEntry) {
            this.cancelNavigationEntry = navigationEntry;
        }

        public final void setErrorCallback$hkdlprofile_release(Function0<Boolean> function0) {
            this.errorCallback = function0;
        }

        public final void setErrorNavigationEntry$hkdlprofile_release(NavigationEntry<?> navigationEntry) {
            this.errorNavigationEntry = navigationEntry;
        }

        public final void setInternalNavigationAction$hkdlprofile_release(Void r1) {
            this.internalNavigationAction = r1;
        }

        public final void setStickyEventListenerIds$hkdlprofile_release(Set<String> set) {
            Intrinsics.checkNotNullParameter(set, "<set-?>");
            this.stickyEventListenerIds = set;
        }

        public final void setSuccessCallback$hkdlprofile_release(Function0<Boolean> function0) {
            this.successCallback = function0;
        }

        public final void setSuccessNavigationEntry$hkdlprofile_release(NavigationEntry<?> navigationEntry) {
            this.successNavigationEntry = navigationEntry;
        }

        public final Builder withCallbacks(LightBoxCallbacks callbacks) {
            Intrinsics.checkNotNullParameter(callbacks, "callbacks");
            this.callbacks = callbacks;
            return this;
        }

        public final Builder withCancelCallback(Function0<Boolean> cancelCallback) {
            Intrinsics.checkNotNullParameter(cancelCallback, "cancelCallback");
            this.cancelCallback = cancelCallback;
            return this;
        }

        public final Builder withCancelNavigationEntry(NavigationEntry<?> navigationEntry) {
            this.cancelNavigationEntry = navigationEntry;
            return this;
        }

        public final Builder withErrorCallback(Function0<Boolean> errorCallback) {
            Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
            this.errorCallback = errorCallback;
            return this;
        }

        public final Builder withErrorNavigationEntry(NavigationEntry<?> navigationEntry) {
            this.errorNavigationEntry = navigationEntry;
            return this;
        }

        public final Builder withStickyEventListenerId(String stickyEventListenerId) {
            Intrinsics.checkNotNullParameter(stickyEventListenerId, "stickyEventListenerId");
            this.stickyEventListenerIds.add(stickyEventListenerId);
            return this;
        }

        public final Builder withSuccessCallback(Function0<Boolean> successCallback) {
            Intrinsics.checkNotNullParameter(successCallback, "successCallback");
            this.successCallback = successCallback;
            return this;
        }

        public final Builder withSuccessNavigationEntry(NavigationEntry<?> navigationEntry) {
            this.successNavigationEntry = navigationEntry;
            return this;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(com.disney.wdpro.aligator.c cVar, LightBoxNavigatorAction lightBoxNavigatorAction) {
            super(cVar, lightBoxNavigatorAction);
            Intrinsics.checkNotNullParameter(lightBoxNavigatorAction, "navigationAction");
            this.stickyEventListenerIds = new LinkedHashSet();
            this.callbacks = new LightBoxCallbacks() { // from class: com.disney.hkdlprofile.LightBoxNavigationEntry$Builder$callbacks$1
                @Override // com.disney.hkdlprofile.lightbox.LightBoxCallbacks
                public /* bridge */ boolean onCancel() {
                    return super.onCancel();
                }

                @Override // com.disney.hkdlprofile.lightbox.LightBoxCallbacks
                public /* bridge */ boolean onError() {
                    return super.onError();
                }

                @Override // com.disney.hkdlprofile.lightbox.LightBoxCallbacks
                public /* bridge */ boolean onSuccess() {
                    return super.onSuccess();
                }
            };
        }

        @Override // com.disney.wdpro.aligator.NavigationEntry.a
        /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] */
        public NavigationEntry<LightBoxNavigatorAction> build2() {
            return new LightBoxNavigationEntry(this);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0007J\b\u0010\u000e\u001a\u00020\rH\u0007J\b\u0010\u000f\u001a\u00020\rH\u0007J\b\u0010\u0010\u001a\u00020\rH\u0007J\b\u0010\u0011\u001a\u00020\rH\u0007R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/hkdlprofile/LightBoxNavigationEntry$Companion;", "", "<init>", "()V", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lcom/disney/hkdlprofile/LightBoxNavigationEntry;", "CALLBACKS", "", "SUCCESS_NAVIGATION_ENTRY", "ERROR_NAVIGATION_ENTRY", "CANCEL_NAVIGATION_ENTRY", "getBuilderForSignIn", "Lcom/disney/hkdlprofile/LightBoxNavigationEntry$Builder;", "getBuilderForWebSignIn", "getBuilderForUpdateProfile", "getBuilderForCreateAccount", "getBuilderForSecondarySignIn", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Builder getBuilderForCreateAccount() {
            return new Builder(LightBoxNavigatorAction.CREATE_ACCOUNT);
        }

        @JvmStatic
        public final Builder getBuilderForSecondarySignIn() {
            return new Builder(LightBoxNavigatorAction.SECONDARY_SIGN_IN);
        }

        @JvmStatic
        public final Builder getBuilderForSignIn() {
            return new Builder(LightBoxNavigatorAction.SIGN_IN);
        }

        @JvmStatic
        public final Builder getBuilderForUpdateProfile() {
            return new Builder(LightBoxNavigatorAction.UPDATE_PROFILE);
        }

        @JvmStatic
        public final Builder getBuilderForWebSignIn() {
            return new Builder(LightBoxNavigatorAction.WEB_SIGN_IN);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightBoxNavigationEntry(Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.stickyEventListenerIds = new LinkedHashSet();
        this.successCallback = new Function0() { // from class: com.disney.hkdlprofile.a
            public final Object invoke() {
                return Boolean.valueOf(LightBoxNavigationEntry.successCallback$lambda$0());
            }
        };
        this.errorCallback = new Function0() { // from class: com.disney.hkdlprofile.b
            public final Object invoke() {
                return Boolean.valueOf(LightBoxNavigationEntry.errorCallback$lambda$0());
            }
        };
        this.cancelCallback = new Function0() { // from class: com.disney.hkdlprofile.c
            public final Object invoke() {
                return Boolean.valueOf(LightBoxNavigationEntry.cancelCallback$lambda$0());
            }
        };
        this.stickyEventListenerIds = builder.getStickyEventListenerIds$hkdlprofile_release();
        this.successNavigationEntry = builder.getSuccessNavigationEntry$hkdlprofile_release();
        this.errorNavigationEntry = builder.getErrorNavigationEntry$hkdlprofile_release();
        this.cancelNavigationEntry = builder.getCancelNavigationEntry$hkdlprofile_release();
        Function0<Boolean> successCallback$hkdlprofile_release = builder.getSuccessCallback$hkdlprofile_release();
        this.successCallback = successCallback$hkdlprofile_release == null ? new Function0() { // from class: com.disney.hkdlprofile.d
            public final Object invoke() {
                return Boolean.valueOf(LightBoxNavigationEntry._init_$lambda$0());
            }
        } : successCallback$hkdlprofile_release;
        Function0<Boolean> errorCallback$hkdlprofile_release = builder.getErrorCallback$hkdlprofile_release();
        this.errorCallback = errorCallback$hkdlprofile_release == null ? new Function0() { // from class: com.disney.hkdlprofile.e
            public final Object invoke() {
                return Boolean.valueOf(LightBoxNavigationEntry._init_$lambda$1());
            }
        } : errorCallback$hkdlprofile_release;
        Function0<Boolean> cancelCallback$hkdlprofile_release = builder.getCancelCallback$hkdlprofile_release();
        this.cancelCallback = cancelCallback$hkdlprofile_release == null ? new Function0() { // from class: com.disney.hkdlprofile.f
            public final Object invoke() {
                return Boolean.valueOf(LightBoxNavigationEntry._init_$lambda$2());
            }
        } : cancelCallback$hkdlprofile_release;
        setCallbacks(builder.getCallbacks());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$2() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean cancelCallback$lambda$0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean errorCallback$lambda$0() {
        return true;
    }

    @JvmStatic
    public static final Builder getBuilderForCreateAccount() {
        return INSTANCE.getBuilderForCreateAccount();
    }

    @JvmStatic
    public static final Builder getBuilderForSecondarySignIn() {
        return INSTANCE.getBuilderForSecondarySignIn();
    }

    @JvmStatic
    public static final Builder getBuilderForSignIn() {
        return INSTANCE.getBuilderForSignIn();
    }

    @JvmStatic
    public static final Builder getBuilderForUpdateProfile() {
        return INSTANCE.getBuilderForUpdateProfile();
    }

    @JvmStatic
    public static final Builder getBuilderForWebSignIn() {
        return INSTANCE.getBuilderForWebSignIn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean successCallback$lambda$0() {
        return true;
    }

    public final LightBoxCallbacks getCallbacks() {
        LightBoxCallbacks lightBoxCallbacks = this.callbacks;
        if (lightBoxCallbacks != null) {
            return lightBoxCallbacks;
        }
        Intrinsics.throwUninitializedPropertyAccessException("callbacks");
        return null;
    }

    public final Function0<Boolean> getCancelCallback() {
        return this.cancelCallback;
    }

    public final NavigationEntry<?> getCancelNavigationEntry() {
        return this.cancelNavigationEntry;
    }

    public final Function0<Boolean> getErrorCallback() {
        return this.errorCallback;
    }

    public final NavigationEntry<?> getErrorNavigationEntry() {
        return this.errorNavigationEntry;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry
    public Class<?> getInternalTargetClass() {
        return getTarget().getClass();
    }

    public final Set<String> getStickyEventListenerIds() {
        return this.stickyEventListenerIds;
    }

    public final Function0<Boolean> getSuccessCallback() {
        return this.successCallback;
    }

    public final NavigationEntry<?> getSuccessNavigationEntry() {
        return this.successNavigationEntry;
    }

    public final void setCallbacks(LightBoxCallbacks lightBoxCallbacks) {
        Intrinsics.checkNotNullParameter(lightBoxCallbacks, "<set-?>");
        this.callbacks = lightBoxCallbacks;
    }

    public final void setCancelCallback(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.cancelCallback = function0;
    }

    public final void setCancelNavigationEntry(NavigationEntry<?> navigationEntry) {
        this.cancelNavigationEntry = navigationEntry;
    }

    public final void setErrorCallback(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.errorCallback = function0;
    }

    public final void setErrorNavigationEntry(NavigationEntry<?> navigationEntry) {
        this.errorNavigationEntry = navigationEntry;
    }

    public final void setStickyEventListenerIds(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.stickyEventListenerIds = set;
    }

    public final void setSuccessCallback(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.successCallback = function0;
    }

    public final void setSuccessNavigationEntry(NavigationEntry<?> navigationEntry) {
        this.successNavigationEntry = navigationEntry;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, flags);
        dest.writeValue(this.stickyEventListenerIds);
        dest.writeValue(this.successNavigationEntry);
        dest.writeValue(this.errorNavigationEntry);
        dest.writeValue(this.cancelNavigationEntry);
        dest.writeValue(this.successCallback);
        dest.writeValue(this.errorCallback);
        dest.writeValue(this.cancelCallback);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LightBoxNavigationEntry(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcelIn");
        Object value = parcel.readValue(null);
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.disney.hkdlprofile.LightBoxNavigatorAction");
        super(parcel, (LightBoxNavigatorAction) value);
        this.stickyEventListenerIds = new LinkedHashSet();
        this.successCallback = new Function0() { // from class: com.disney.hkdlprofile.a
            public final Object invoke() {
                return Boolean.valueOf(LightBoxNavigationEntry.successCallback$lambda$0());
            }
        };
        this.errorCallback = new Function0() { // from class: com.disney.hkdlprofile.b
            public final Object invoke() {
                return Boolean.valueOf(LightBoxNavigationEntry.errorCallback$lambda$0());
            }
        };
        this.cancelCallback = new Function0() { // from class: com.disney.hkdlprofile.c
            public final Object invoke() {
                return Boolean.valueOf(LightBoxNavigationEntry.cancelCallback$lambda$0());
            }
        };
        Object value2 = parcel.readValue(null);
        Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.MutableSet<kotlin.String>");
        this.stickyEventListenerIds = TypeIntrinsics.asMutableSet(value2);
        this.successNavigationEntry = (NavigationEntry) parcel.readValue(null);
        this.errorNavigationEntry = (NavigationEntry) parcel.readValue(null);
        this.cancelNavigationEntry = (NavigationEntry) parcel.readValue(null);
        Object value3 = parcel.readValue(null);
        Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Function0<kotlin.Boolean>");
        this.successCallback = (Function0) TypeIntrinsics.beforeCheckcastToFunctionOfArity(value3, 0);
        Object value4 = parcel.readValue(null);
        Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Function0<kotlin.Boolean>");
        this.errorCallback = (Function0) TypeIntrinsics.beforeCheckcastToFunctionOfArity(value4, 0);
        Object value5 = parcel.readValue(null);
        Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type kotlin.Function0<kotlin.Boolean>");
        this.cancelCallback = (Function0) TypeIntrinsics.beforeCheckcastToFunctionOfArity(value5, 0);
    }
}
