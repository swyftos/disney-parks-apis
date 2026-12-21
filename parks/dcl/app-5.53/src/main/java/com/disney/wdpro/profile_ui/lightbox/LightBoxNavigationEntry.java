package com.disney.wdpro.profile_ui.lightbox;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: LightBoxNavigationEntry.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002>=B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00020\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\"\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R(\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00106\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00101\u001a\u0004\b7\u00103\"\u0004\b8\u00105R\u0011\u0010<\u001a\u0002098F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigatorAction;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;)V", "Landroid/os/Parcel;", "parcelIn", "(Landroid/os/Parcel;)V", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "getInternalTargetClass", "()Ljava/lang/Class;", "", "", "stickyEventListenerIds", "Ljava/util/Set;", "getStickyEventListenerIds", "()Ljava/util/Set;", "setStickyEventListenerIds", "(Ljava/util/Set;)V", "successNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getSuccessNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "setSuccessNavigationEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "errorNavigationEntry", "getErrorNavigationEntry", "setErrorNavigationEntry", "cancelNavigationEntry", "getCancelNavigationEntry", "setCancelNavigationEntry", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "callbacks", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "getCallbacks", "()Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "setCallbacks", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;)V", "", "source", "Ljava/lang/Object;", "getSource", "()Ljava/lang/Object;", "setSource", "(Ljava/lang/Object;)V", "destination", "getDestination", "setDestination", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "getEventData", "()Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "eventData", "Companion", "Builder", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LightBoxNavigationEntry extends NavigationEntry<LightBoxNavigatorAction> {
    private LightBoxCallbacks callbacks;
    private NavigationEntry<?> cancelNavigationEntry;
    private Object destination;
    private NavigationEntry<?> errorNavigationEntry;
    private Object source;
    private Set<String> stickyEventListenerIds;
    private NavigationEntry<?> successNavigationEntry;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    public static final Parcelable.Creator<LightBoxNavigationEntry> CREATOR = new Parcelable.Creator<LightBoxNavigationEntry>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry$Companion$CREATOR$1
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

    public final Set<String> getStickyEventListenerIds() {
        return this.stickyEventListenerIds;
    }

    public final NavigationEntry<?> getSuccessNavigationEntry() {
        return this.successNavigationEntry;
    }

    public final NavigationEntry<?> getErrorNavigationEntry() {
        return this.errorNavigationEntry;
    }

    public final NavigationEntry<?> getCancelNavigationEntry() {
        return this.cancelNavigationEntry;
    }

    public final LightBoxCallbacks getCallbacks() {
        return this.callbacks;
    }

    public final Object getSource() {
        return this.source;
    }

    public final void setSource(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<set-?>");
        this.source = obj;
    }

    public final Object getDestination() {
        return this.destination;
    }

    public final void setDestination(Object obj) {
        this.destination = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightBoxNavigationEntry(Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.stickyEventListenerIds = new LinkedHashSet();
        this.stickyEventListenerIds = builder.getStickyEventListenerIds$profile_ui_release();
        this.successNavigationEntry = builder.getSuccessNavigationEntry$profile_ui_release();
        this.errorNavigationEntry = builder.getErrorNavigationEntry$profile_ui_release();
        this.cancelNavigationEntry = builder.getCancelNavigationEntry$profile_ui_release();
        this.callbacks = builder.getCallbacks();
        this.source = builder.getSource();
        this.destination = builder.getDestination();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LightBoxNavigationEntry(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcelIn");
        Object value = parcel.readValue(null);
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.lightbox.LightBoxNavigatorAction");
        super(parcel, (LightBoxNavigatorAction) value);
        this.stickyEventListenerIds = new LinkedHashSet();
        Object value2 = parcel.readValue(null);
        Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.MutableSet<kotlin.String>");
        this.stickyEventListenerIds = TypeIntrinsics.asMutableSet(value2);
        this.successNavigationEntry = (NavigationEntry) parcel.readValue(null);
        this.errorNavigationEntry = (NavigationEntry) parcel.readValue(null);
        this.cancelNavigationEntry = (NavigationEntry) parcel.readValue(null);
        Object value3 = parcel.readValue(null);
        Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks");
        this.callbacks = (LightBoxCallbacks) value3;
        Object value4 = parcel.readValue(null);
        Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Any");
        this.source = value4;
        this.destination = parcel.readValue(null);
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, flags);
        dest.writeValue(this.stickyEventListenerIds);
        dest.writeValue(this.successNavigationEntry);
        dest.writeValue(this.errorNavigationEntry);
        dest.writeValue(this.cancelNavigationEntry);
        dest.writeValue(this.callbacks);
        dest.writeValue(this.source);
        dest.writeValue(this.destination);
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry
    public Class<LightBoxNavigatorAction> getInternalTargetClass() {
        return getTarget().getClass();
    }

    public final NewRelicLogger.EventData getEventData() {
        return new NewRelicLogger.EventData(null, null, null, null, this.source, this.destination, null, null, null, 463, null);
    }

    /* JADX INFO: compiled from: LightBoxNavigationEntry.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u0007R\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0015\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Companion;", "", "<init>", "()V", "source", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "getBuilderForReauth", "(Ljava/lang/Object;)Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "getBuilderForCreateAccount", "getBuilderForUpdateProfile", "getBuilderForSecondarySignIn", "", "CALLBACKS", "Ljava/lang/String;", "CANCEL_NAVIGATION_ENTRY", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "CREATOR", "Landroid/os/Parcelable$Creator;", "DESTINATION", "ERROR_NAVIGATION_ENTRY", "SOURCE", "SUCCESS_NAVIGATION_ENTRY", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Builder getBuilderForReauth(Object source) {
            Intrinsics.checkNotNullParameter(source, "source");
            DLog.d("getBuilderForReauth(" + source.getClass().getName() + ")", new Object[0]);
            return new Builder(LightBoxNavigatorAction.REAUTH, source);
        }

        @JvmStatic
        public final Builder getBuilderForCreateAccount(Object source) {
            Intrinsics.checkNotNullParameter(source, "source");
            DLog.d("getBuilderForCreateAccount(" + source.getClass().getName() + ")", new Object[0]);
            return new Builder(LightBoxNavigatorAction.CREATE_ACCOUNT, source);
        }

        @JvmStatic
        public final Builder getBuilderForUpdateProfile(Object source) {
            Intrinsics.checkNotNullParameter(source, "source");
            DLog.d("getBuilderForUpdateProfile(" + source.getClass().getName() + ")", new Object[0]);
            return new Builder(LightBoxNavigatorAction.UPDATE_PROFILE, source);
        }

        @JvmStatic
        public final Builder getBuilderForSecondarySignIn(Object source) {
            Intrinsics.checkNotNullParameter(source, "source");
            DLog.d("getBuilderForSecondarySignIn(" + source.getClass().getName() + ")", new Object[0]);
            return new Builder(LightBoxNavigatorAction.SECONDARY_SIGN_IN, source);
        }
    }

    /* JADX INFO: compiled from: LightBoxNavigationEntry.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0000H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0015R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010'\u001a\b\u0012\u0002\b\u0003\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R(\u0010*\u001a\b\u0012\u0002\b\u0003\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R\"\u0010\u0011\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u00102\u001a\u0004\b7\u00104\"\u0004\b8\u00106¨\u00069"}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "Lcom/disney/wdpro/aligator/NavigationEntry$Builder;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigatorAction;", "navigationAction", "", "source", "<init>", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigatorAction;Ljava/lang/Object;)V", "Lcom/disney/wdpro/aligator/Navigator;", "navigator", "(Lcom/disney/wdpro/aligator/Navigator;Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigatorAction;Ljava/lang/Object;)V", "self", "()Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "build", "()Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "callbacks", "withCallbacks", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;)Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "withSource", "(Ljava/lang/Object;)Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "destination", "withDestination", "", "", "stickyEventListenerIds", "Ljava/util/Set;", "getStickyEventListenerIds$profile_ui_release", "()Ljava/util/Set;", "setStickyEventListenerIds$profile_ui_release", "(Ljava/util/Set;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "successNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getSuccessNavigationEntry$profile_ui_release", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "setSuccessNavigationEntry$profile_ui_release", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "errorNavigationEntry", "getErrorNavigationEntry$profile_ui_release", "setErrorNavigationEntry$profile_ui_release", "cancelNavigationEntry", "getCancelNavigationEntry$profile_ui_release", "setCancelNavigationEntry$profile_ui_release", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "getCallbacks$profile_ui_release", "()Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "setCallbacks$profile_ui_release", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;)V", "Ljava/lang/Object;", "getSource$profile_ui_release", "()Ljava/lang/Object;", "setSource$profile_ui_release", "(Ljava/lang/Object;)V", "getDestination$profile_ui_release", "setDestination$profile_ui_release", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Builder extends NavigationEntry.Builder<Builder, LightBoxNavigatorAction> {
        private LightBoxCallbacks callbacks;
        private NavigationEntry<?> cancelNavigationEntry;
        private Object destination;
        private NavigationEntry<?> errorNavigationEntry;
        private Object source;
        private Set<String> stickyEventListenerIds;
        private NavigationEntry<?> successNavigationEntry;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        public Builder self() {
            return this;
        }

        public final Set<String> getStickyEventListenerIds$profile_ui_release() {
            return this.stickyEventListenerIds;
        }

        public final NavigationEntry<?> getSuccessNavigationEntry$profile_ui_release() {
            return this.successNavigationEntry;
        }

        public final NavigationEntry<?> getErrorNavigationEntry$profile_ui_release() {
            return this.errorNavigationEntry;
        }

        public final NavigationEntry<?> getCancelNavigationEntry$profile_ui_release() {
            return this.cancelNavigationEntry;
        }

        /* JADX INFO: renamed from: getCallbacks$profile_ui_release, reason: from getter */
        public final LightBoxCallbacks getCallbacks() {
            return this.callbacks;
        }

        /* JADX INFO: renamed from: getSource$profile_ui_release, reason: from getter */
        public final Object getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: getDestination$profile_ui_release, reason: from getter */
        public final Object getDestination() {
            return this.destination;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(LightBoxNavigatorAction lightBoxNavigatorAction, Object obj) {
            this(null, lightBoxNavigatorAction, obj);
            Intrinsics.checkNotNullParameter(lightBoxNavigatorAction, "navigationAction");
            Intrinsics.checkNotNullParameter(obj, "source");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(Navigator navigator, LightBoxNavigatorAction lightBoxNavigatorAction, Object obj) {
            super(navigator, lightBoxNavigatorAction);
            Intrinsics.checkNotNullParameter(lightBoxNavigatorAction, "navigationAction");
            Intrinsics.checkNotNullParameter(obj, "source");
            this.stickyEventListenerIds = new LinkedHashSet();
            this.callbacks = new LightBoxCallbacks() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry$Builder$callbacks$1
            };
            this.source = obj;
        }

        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        /* JADX INFO: renamed from: build, reason: avoid collision after fix types in other method */
        public NavigationEntry<LightBoxNavigatorAction> build2() {
            return new LightBoxNavigationEntry(this);
        }

        public final Builder withCallbacks(LightBoxCallbacks callbacks) {
            Intrinsics.checkNotNullParameter(callbacks, "callbacks");
            this.callbacks = callbacks;
            return this;
        }

        public final Builder withSource(Object source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.source = source;
            return this;
        }

        public final Builder withDestination(Object destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            this.destination = destination;
            return this;
        }
    }
}
