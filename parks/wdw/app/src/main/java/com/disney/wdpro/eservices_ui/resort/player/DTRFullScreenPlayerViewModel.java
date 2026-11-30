package com.disney.wdpro.eservices_ui.resort.player;

import androidx.lifecycle.d0;
import androidx.lifecycle.r1;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002:\u0002#$B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0004J\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u0004J\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u0004J\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u0004J\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u0004J\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0004J\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0004J\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0004J\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0004J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0004J\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0004J\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0004R\u0016\u0010\u0016\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00188F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00188F¢\u0006\u0006\u001a\u0004\b!\u0010\u001f¨\u0006%"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "<init>", "()V", "", "enabled", "", "onAccessibilityModeEnabled", "(Z)V", "onPlayerBuffering", "onPlayerReady", "onPlayerEnded", "onStart", "onResume", "onPause", "onStop", "onPlayerError", "onLandscapeModeEntered", "onPortraitModeEntered", "onResetVideoButtonPressed", "onTryAgainButtonPressed", "isAccessibilityModeEnabled", "Z", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State;", "playerStatesMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events;", "playerEventsMutableLiveData", "getPlayerStatesLiveData", "()Lcom/disney/wdpro/commons/livedata/b;", "playerStatesLiveData", "getPlayerEventsLiveData", "playerEventsLiveData", "State", "Events", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DTRFullScreenPlayerViewModel extends r1 implements d0 {
    private boolean isAccessibilityModeEnabled;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<State> playerStatesMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Events> playerEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events;", "", "<init>", "()V", "OnRestartVideo", "OnPlayerReady", "OnPlayerEnded", "OnPlayerBuffering", "OnPlayerError", "OnAccessibilityEnabled", "OnEnterFullScreenMode", "OnExitFullScreenMode", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnAccessibilityEnabled;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnEnterFullScreenMode;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnExitFullScreenMode;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnPlayerBuffering;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnPlayerEnded;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnPlayerError;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnPlayerReady;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnRestartVideo;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Events {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnAccessibilityEnabled;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events;", "isEnabled", "", "<init>", "(Z)V", "()Z", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnAccessibilityEnabled extends Events {
            private final boolean isEnabled;

            public OnAccessibilityEnabled(boolean z) {
                super(null);
                this.isEnabled = z;
            }

            /* JADX INFO: renamed from: isEnabled, reason: from getter */
            public final boolean getIsEnabled() {
                return this.isEnabled;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnEnterFullScreenMode;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnEnterFullScreenMode extends Events {

            @NotNull
            public static final OnEnterFullScreenMode INSTANCE = new OnEnterFullScreenMode();

            private OnEnterFullScreenMode() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnExitFullScreenMode;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnExitFullScreenMode extends Events {

            @NotNull
            public static final OnExitFullScreenMode INSTANCE = new OnExitFullScreenMode();

            private OnExitFullScreenMode() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnPlayerBuffering;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnPlayerBuffering extends Events {

            @NotNull
            public static final OnPlayerBuffering INSTANCE = new OnPlayerBuffering();

            private OnPlayerBuffering() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnPlayerEnded;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnPlayerEnded extends Events {

            @NotNull
            public static final OnPlayerEnded INSTANCE = new OnPlayerEnded();

            private OnPlayerEnded() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnPlayerError;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnPlayerError extends Events {

            @NotNull
            public static final OnPlayerError INSTANCE = new OnPlayerError();

            private OnPlayerError() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnPlayerReady;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnPlayerReady extends Events {

            @NotNull
            public static final OnPlayerReady INSTANCE = new OnPlayerReady();

            private OnPlayerReady() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events$OnRestartVideo;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnRestartVideo extends Events {

            @NotNull
            public static final OnRestartVideo INSTANCE = new OnRestartVideo();

            private OnRestartVideo() {
                super(null);
            }
        }

        public /* synthetic */ Events(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Events() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State;", "", "<init>", "()V", "OnStart", "OnResume", "OnPause", "OnStop", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State$OnPause;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State$OnResume;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State$OnStart;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State$OnStop;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class State {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State$OnPause;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnPause extends State {

            @NotNull
            public static final OnPause INSTANCE = new OnPause();

            private OnPause() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State$OnResume;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnResume extends State {

            @NotNull
            public static final OnResume INSTANCE = new OnResume();

            private OnResume() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State$OnStart;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnStart extends State {

            @NotNull
            public static final OnStart INSTANCE = new OnStart();

            private OnStart() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State$OnStop;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnStop extends State {

            @NotNull
            public static final OnStop INSTANCE = new OnStop();

            private OnStop() {
                super(null);
            }
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private State() {
        }
    }

    @Inject
    public DTRFullScreenPlayerViewModel() {
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<Events> getPlayerEventsLiveData() {
        return this.playerEventsMutableLiveData;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<State> getPlayerStatesLiveData() {
        return this.playerStatesMutableLiveData;
    }

    public final void onAccessibilityModeEnabled(boolean enabled) {
        this.isAccessibilityModeEnabled = enabled;
        this.playerEventsMutableLiveData.postValue(new Events.OnAccessibilityEnabled(enabled));
    }

    public final void onLandscapeModeEntered() {
        if (this.isAccessibilityModeEnabled) {
            return;
        }
        this.playerEventsMutableLiveData.postValue(Events.OnEnterFullScreenMode.INSTANCE);
    }

    public final void onPause() {
        this.playerStatesMutableLiveData.postValue(State.OnPause.INSTANCE);
    }

    public final void onPlayerBuffering() {
        this.playerEventsMutableLiveData.postValue(Events.OnPlayerBuffering.INSTANCE);
    }

    public final void onPlayerEnded() {
        this.playerEventsMutableLiveData.postValue(Events.OnPlayerEnded.INSTANCE);
    }

    public final void onPlayerError() {
        this.playerEventsMutableLiveData.postValue(Events.OnPlayerError.INSTANCE);
    }

    public final void onPlayerReady() {
        this.playerEventsMutableLiveData.postValue(Events.OnPlayerReady.INSTANCE);
    }

    public final void onPortraitModeEntered() {
        if (this.isAccessibilityModeEnabled) {
            return;
        }
        this.playerEventsMutableLiveData.postValue(Events.OnExitFullScreenMode.INSTANCE);
    }

    public final void onResetVideoButtonPressed() {
        this.playerEventsMutableLiveData.postValue(Events.OnRestartVideo.INSTANCE);
    }

    public final void onResume() {
        this.playerStatesMutableLiveData.postValue(State.OnResume.INSTANCE);
    }

    public final void onStart() {
        this.playerStatesMutableLiveData.postValue(State.OnStart.INSTANCE);
    }

    public final void onStop() {
        this.playerStatesMutableLiveData.postValue(State.OnStop.INSTANCE);
    }

    public final void onTryAgainButtonPressed() {
        this.playerEventsMutableLiveData.postValue(Events.OnRestartVideo.INSTANCE);
    }
}
