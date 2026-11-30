package com.disney.wdpro.profile_ui.lightbox;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002:;B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tJ\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020/H\u0016J\u0016\u00100\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010\u00020\u000201H\u0016J\u0010\u00107\u001a\u00020,2\b\u00108\u001a\u0004\u0018\u000109R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R \u0010\u0019\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u0011\u00103\u001a\u0002048F¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006<"}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigatorAction;", "builder", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "<init>", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;)V", "parcelIn", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "stickyEventListenerIds", "", "", "getStickyEventListenerIds", "()Ljava/util/Set;", "setStickyEventListenerIds", "(Ljava/util/Set;)V", "successNavigationEntry", "getSuccessNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "setSuccessNavigationEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "errorNavigationEntry", "getErrorNavigationEntry", "setErrorNavigationEntry", "cancelNavigationEntry", "getCancelNavigationEntry", "setCancelNavigationEntry", "callbacks", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "getCallbacks", "()Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "setCallbacks", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;)V", "source", "", "getSource", "()Ljava/lang/Object;", "setSource", "(Ljava/lang/Object;)V", "destination", "getDestination", "setDestination", "writeToParcel", "", "dest", "flags", "", "getInternalTargetClass", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "eventData", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "getEventData", "()Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "applyBundle", "bundle", "Landroid/os/Bundle;", "Companion", "Builder", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LightBoxNavigationEntry extends NavigationEntry<LightBoxNavigatorAction> {

    @NotNull
    public static final String CALLBACKS = "LightBoxCallbacks";

    @NotNull
    public static final String CANCEL_NAVIGATION_ENTRY = "CancelNavigationEntry";

    @NotNull
    public static final String DESTINATION = "Destination";

    @NotNull
    public static final String ERROR_NAVIGATION_ENTRY = "ErrorNavigationEntry";

    @NotNull
    public static final String SOURCE = "Source";

    @NotNull
    public static final String SUCCESS_NAVIGATION_ENTRY = "SuccessNavigationEntry";

    @NotNull
    private LightBoxCallbacks callbacks;

    @Nullable
    private NavigationEntry<?> cancelNavigationEntry;

    @Nullable
    private Object destination;

    @Nullable
    private NavigationEntry<?> errorNavigationEntry;

    @NotNull
    private Object source;

    @NotNull
    private Set<String> stickyEventListenerIds;

    @Nullable
    private NavigationEntry<?> successNavigationEntry;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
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

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u001f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0000H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u00002\f\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\u00002\f\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\u00002\f\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0004¢\u0006\u0004\b!\u0010\u001fR(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010)\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u0010/\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R(\u00102\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010*\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.R\"\u0010\u001b\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010 \u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010:\u001a\u0004\b?\u0010<\"\u0004\b@\u0010>¨\u0006A"}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "Lcom/disney/wdpro/aligator/NavigationEntry$a;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigatorAction;", "navigationAction", "", "source", "<init>", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigatorAction;Ljava/lang/Object;)V", "Lcom/disney/wdpro/aligator/c;", "navigator", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigatorAction;Ljava/lang/Object;)V", "self", "()Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "build", "()Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "", "stickyEventListenerId", "withStickyEventListenerId", "(Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "withSuccessNavigationEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "withErrorNavigationEntry", "withCancelNavigationEntry", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "callbacks", "withCallbacks", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;)Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "withSource", "(Ljava/lang/Object;)Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "destination", "withDestination", "", "stickyEventListenerIds", "Ljava/util/Set;", "getStickyEventListenerIds$profile_ui_release", "()Ljava/util/Set;", "setStickyEventListenerIds$profile_ui_release", "(Ljava/util/Set;)V", "successNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getSuccessNavigationEntry$profile_ui_release", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "setSuccessNavigationEntry$profile_ui_release", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "errorNavigationEntry", "getErrorNavigationEntry$profile_ui_release", "setErrorNavigationEntry$profile_ui_release", "cancelNavigationEntry", "getCancelNavigationEntry$profile_ui_release", "setCancelNavigationEntry$profile_ui_release", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "getCallbacks$profile_ui_release", "()Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "setCallbacks$profile_ui_release", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;)V", "Ljava/lang/Object;", "getSource$profile_ui_release", "()Ljava/lang/Object;", "setSource$profile_ui_release", "(Ljava/lang/Object;)V", "getDestination$profile_ui_release", "setDestination$profile_ui_release", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder extends NavigationEntry.a<Builder, LightBoxNavigatorAction> {

        @NotNull
        private LightBoxCallbacks callbacks;

        @Nullable
        private NavigationEntry<?> cancelNavigationEntry;

        @Nullable
        private Object destination;

        @Nullable
        private NavigationEntry<?> errorNavigationEntry;

        @NotNull
        private Object source;

        @NotNull
        private Set<String> stickyEventListenerIds;

        @Nullable
        private NavigationEntry<?> successNavigationEntry;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull LightBoxNavigatorAction lightBoxNavigatorAction, @NotNull Object obj) {
            this(null, lightBoxNavigatorAction, obj);
            Intrinsics.checkNotNullParameter(lightBoxNavigatorAction, "navigationAction");
            Intrinsics.checkNotNullParameter(obj, "source");
        }

        @NotNull
        /* JADX INFO: renamed from: getCallbacks$profile_ui_release, reason: from getter */
        public final LightBoxCallbacks getCallbacks() {
            return this.callbacks;
        }

        @Nullable
        public final NavigationEntry<?> getCancelNavigationEntry$profile_ui_release() {
            return this.cancelNavigationEntry;
        }

        @Nullable
        /* JADX INFO: renamed from: getDestination$profile_ui_release, reason: from getter */
        public final Object getDestination() {
            return this.destination;
        }

        @Nullable
        public final NavigationEntry<?> getErrorNavigationEntry$profile_ui_release() {
            return this.errorNavigationEntry;
        }

        @NotNull
        /* JADX INFO: renamed from: getSource$profile_ui_release, reason: from getter */
        public final Object getSource() {
            return this.source;
        }

        @NotNull
        public final Set<String> getStickyEventListenerIds$profile_ui_release() {
            return this.stickyEventListenerIds;
        }

        @Nullable
        public final NavigationEntry<?> getSuccessNavigationEntry$profile_ui_release() {
            return this.successNavigationEntry;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @NotNull
        public Builder self() {
            return this;
        }

        public final void setCallbacks$profile_ui_release(@NotNull LightBoxCallbacks lightBoxCallbacks) {
            Intrinsics.checkNotNullParameter(lightBoxCallbacks, "<set-?>");
            this.callbacks = lightBoxCallbacks;
        }

        public final void setCancelNavigationEntry$profile_ui_release(@Nullable NavigationEntry<?> navigationEntry) {
            this.cancelNavigationEntry = navigationEntry;
        }

        public final void setDestination$profile_ui_release(@Nullable Object obj) {
            this.destination = obj;
        }

        public final void setErrorNavigationEntry$profile_ui_release(@Nullable NavigationEntry<?> navigationEntry) {
            this.errorNavigationEntry = navigationEntry;
        }

        public final void setSource$profile_ui_release(@NotNull Object obj) {
            Intrinsics.checkNotNullParameter(obj, "<set-?>");
            this.source = obj;
        }

        public final void setStickyEventListenerIds$profile_ui_release(@NotNull Set<String> set) {
            Intrinsics.checkNotNullParameter(set, "<set-?>");
            this.stickyEventListenerIds = set;
        }

        public final void setSuccessNavigationEntry$profile_ui_release(@Nullable NavigationEntry<?> navigationEntry) {
            this.successNavigationEntry = navigationEntry;
        }

        @NotNull
        public final Builder withCallbacks(@NotNull LightBoxCallbacks callbacks) {
            Intrinsics.checkNotNullParameter(callbacks, "callbacks");
            this.callbacks = callbacks;
            return this;
        }

        @NotNull
        public final Builder withCancelNavigationEntry(@Nullable NavigationEntry<?> navigationEntry) {
            this.cancelNavigationEntry = navigationEntry;
            return this;
        }

        @NotNull
        public final Builder withDestination(@NotNull Object destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            this.destination = destination;
            return this;
        }

        @NotNull
        public final Builder withErrorNavigationEntry(@Nullable NavigationEntry<?> navigationEntry) {
            this.errorNavigationEntry = navigationEntry;
            return this;
        }

        @NotNull
        public final Builder withSource(@NotNull Object source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.source = source;
            return this;
        }

        @NotNull
        public final Builder withStickyEventListenerId(@NotNull String stickyEventListenerId) {
            Intrinsics.checkNotNullParameter(stickyEventListenerId, "stickyEventListenerId");
            this.stickyEventListenerIds.add(stickyEventListenerId);
            return this;
        }

        @NotNull
        public final Builder withSuccessNavigationEntry(@Nullable NavigationEntry<?> navigationEntry) {
            this.successNavigationEntry = navigationEntry;
            return this;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@Nullable c cVar, @NotNull LightBoxNavigatorAction lightBoxNavigatorAction, @NotNull Object obj) {
            super(cVar, lightBoxNavigatorAction);
            Intrinsics.checkNotNullParameter(lightBoxNavigatorAction, "navigationAction");
            Intrinsics.checkNotNullParameter(obj, "source");
            this.stickyEventListenerIds = new LinkedHashSet();
            this.callbacks = new LightBoxCallbacks() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry$Builder$callbacks$1
            };
            this.source = obj;
        }

        @NotNull
        public LightBoxNavigationEntry build() {
            return new LightBoxNavigationEntry(this);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0007J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0007J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0007J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0007J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0007R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Companion;", "", "<init>", "()V", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "CALLBACKS", "", "SOURCE", "DESTINATION", "SUCCESS_NAVIGATION_ENTRY", "ERROR_NAVIGATION_ENTRY", "CANCEL_NAVIGATION_ENTRY", "getBuilderForSignIn", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "source", "getBuilderForReauth", "getBuilderForCreateAccount", "getBuilderForUpdateProfile", "getBuilderForSecondarySignIn", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder getBuilderForCreateAccount(@NotNull Object source) {
            Intrinsics.checkNotNullParameter(source, "source");
            source.getClass();
            return new Builder(LightBoxNavigatorAction.CREATE_ACCOUNT, source);
        }

        @JvmStatic
        @NotNull
        public final Builder getBuilderForReauth(@NotNull Object source) {
            Intrinsics.checkNotNullParameter(source, "source");
            source.getClass();
            return new Builder(LightBoxNavigatorAction.REAUTH, source);
        }

        @JvmStatic
        @NotNull
        public final Builder getBuilderForSecondarySignIn(@NotNull Object source) {
            Intrinsics.checkNotNullParameter(source, "source");
            source.getClass();
            return new Builder(LightBoxNavigatorAction.SECONDARY_SIGN_IN, source);
        }

        @JvmStatic
        @NotNull
        public final Builder getBuilderForSignIn(@NotNull Object source) {
            Intrinsics.checkNotNullParameter(source, "source");
            source.getClass();
            return new Builder(LightBoxNavigatorAction.SIGN_IN, source);
        }

        @JvmStatic
        @NotNull
        public final Builder getBuilderForUpdateProfile(@NotNull Object source) {
            Intrinsics.checkNotNullParameter(source, "source");
            source.getClass();
            return new Builder(LightBoxNavigatorAction.UPDATE_PROFILE, source);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightBoxNavigationEntry(@NotNull Builder builder) {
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

    @JvmStatic
    @NotNull
    public static final Builder getBuilderForCreateAccount(@NotNull Object obj) {
        return INSTANCE.getBuilderForCreateAccount(obj);
    }

    @JvmStatic
    @NotNull
    public static final Builder getBuilderForReauth(@NotNull Object obj) {
        return INSTANCE.getBuilderForReauth(obj);
    }

    @JvmStatic
    @NotNull
    public static final Builder getBuilderForSecondarySignIn(@NotNull Object obj) {
        return INSTANCE.getBuilderForSecondarySignIn(obj);
    }

    @JvmStatic
    @NotNull
    public static final Builder getBuilderForSignIn(@NotNull Object obj) {
        return INSTANCE.getBuilderForSignIn(obj);
    }

    @JvmStatic
    @NotNull
    public static final Builder getBuilderForUpdateProfile(@NotNull Object obj) {
        return INSTANCE.getBuilderForUpdateProfile(obj);
    }

    public final void applyBundle(@Nullable Bundle bundle) {
        if (bundle != null) {
            this.successNavigationEntry = bundle.getParcelable(SUCCESS_NAVIGATION_ENTRY);
            this.errorNavigationEntry = bundle.getParcelable(ERROR_NAVIGATION_ENTRY);
            this.cancelNavigationEntry = bundle.getParcelable(CANCEL_NAVIGATION_ENTRY);
            Serializable serializable = bundle.getSerializable(CALLBACKS);
            LightBoxCallbacks lightBoxCallbacks = serializable instanceof LightBoxCallbacks ? (LightBoxCallbacks) serializable : null;
            if (lightBoxCallbacks != null) {
                this.callbacks = lightBoxCallbacks;
            }
            String string = bundle.getString(SOURCE);
            if (string != null) {
                this.source = string;
            }
            String string2 = bundle.getString(DESTINATION);
            if (string2 != null) {
                this.destination = string2;
            }
        }
    }

    @NotNull
    public final LightBoxCallbacks getCallbacks() {
        return this.callbacks;
    }

    @Nullable
    public final NavigationEntry<?> getCancelNavigationEntry() {
        return this.cancelNavigationEntry;
    }

    @Nullable
    public final Object getDestination() {
        return this.destination;
    }

    @Nullable
    public final NavigationEntry<?> getErrorNavigationEntry() {
        return this.errorNavigationEntry;
    }

    @NotNull
    public final NewRelicLogger.EventData getEventData() {
        return new NewRelicLogger.EventData(null, null, null, null, null, null, this.source, this.destination, null, null, null, false, 3903, null);
    }

    @NotNull
    public Class<LightBoxNavigatorAction> getInternalTargetClass() {
        return getTarget().getClass();
    }

    @NotNull
    public final Object getSource() {
        return this.source;
    }

    @NotNull
    public final Set<String> getStickyEventListenerIds() {
        return this.stickyEventListenerIds;
    }

    @Nullable
    public final NavigationEntry<?> getSuccessNavigationEntry() {
        return this.successNavigationEntry;
    }

    public final void setCallbacks(@NotNull LightBoxCallbacks lightBoxCallbacks) {
        Intrinsics.checkNotNullParameter(lightBoxCallbacks, "<set-?>");
        this.callbacks = lightBoxCallbacks;
    }

    public final void setCancelNavigationEntry(@Nullable NavigationEntry<?> navigationEntry) {
        this.cancelNavigationEntry = navigationEntry;
    }

    public final void setDestination(@Nullable Object obj) {
        this.destination = obj;
    }

    public final void setErrorNavigationEntry(@Nullable NavigationEntry<?> navigationEntry) {
        this.errorNavigationEntry = navigationEntry;
    }

    public final void setSource(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<set-?>");
        this.source = obj;
    }

    public final void setStickyEventListenerIds(@NotNull Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.stickyEventListenerIds = set;
    }

    public final void setSuccessNavigationEntry(@Nullable NavigationEntry<?> navigationEntry) {
        this.successNavigationEntry = navigationEntry;
    }

    public void writeToParcel(@NotNull Parcel dest, int flags) {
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

    /* JADX WARN: Illegal instructions before constructor call */
    public LightBoxNavigationEntry(@NotNull Parcel parcel) {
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
}
