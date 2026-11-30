package com.disney.wdpro.profile_ui.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/AvatarError;", "", "<init>", "()V", "FetchError", "UpdateError", "Lcom/disney/wdpro/profile_ui/model/AvatarError$FetchError;", "Lcom/disney/wdpro/profile_ui/model/AvatarError$UpdateError;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AvatarError {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/AvatarError$FetchError;", "Lcom/disney/wdpro/profile_ui/model/AvatarError;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchError extends AvatarError {

        @NotNull
        public static final FetchError INSTANCE = new FetchError();

        private FetchError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/AvatarError$UpdateError;", "Lcom/disney/wdpro/profile_ui/model/AvatarError;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateError extends AvatarError {

        @NotNull
        public static final UpdateError INSTANCE = new UpdateError();

        private UpdateError() {
            super(null);
        }
    }

    public /* synthetic */ AvatarError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AvatarError() {
    }
}
