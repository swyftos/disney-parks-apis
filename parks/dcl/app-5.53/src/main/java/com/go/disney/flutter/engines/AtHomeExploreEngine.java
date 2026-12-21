package com.go.disney.flutter.engines;

import android.app.Activity;
import android.net.Uri;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.AtHomeStateEngine;
import com.go.disney.flutter.data.NativeParameterType;
import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.data.model.DclFlutterExploreData;
import com.go.disney.flutter.listeners.AuthTokenListener;
import com.go.disney.flutter.listeners.FlutterBaseListener;
import com.go.disney.flutter.managers.FlutterEngineManager;
import com.go.disney.flutter.utils.FlutterUtils;
import com.go.disney.flutter.view.DclFlutterBaseFragment;
import com.go.disney.flutter.view.DclFlutterViewModel;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMethodCodec;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeExploreEngine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b0\b\u0086\b\u0018\u0000 l2\u00020\u00012\u00020\u0002:\u0001lB\u0091\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0019\u0010\"\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u001c¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u001c¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\u001c¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u00020\u001cH\u0016¢\u0006\u0004\b(\u0010%J\u000f\u0010)\u001a\u00020\u0003H\u0016¢\u0006\u0004\b)\u0010*J3\u0010/\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u001cH\u0016¢\u0006\u0004\b1\u0010%J\r\u00102\u001a\u00020\u001c¢\u0006\u0004\b2\u0010%J\r\u00103\u001a\u00020\u001c¢\u0006\u0004\b3\u0010%J\r\u00104\u001a\u00020\u001c¢\u0006\u0004\b4\u0010%J\u000f\u00105\u001a\u00020\u001cH\u0016¢\u0006\u0004\b5\u0010%J\u000f\u00106\u001a\u00020\u001cH\u0016¢\u0006\u0004\b6\u0010%J\u000f\u00107\u001a\u00020\u001cH\u0016¢\u0006\u0004\b7\u0010%J\u0010\u00108\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010;\u001a\u00020:HÖ\u0001¢\u0006\u0004\b;\u0010<J\u001a\u0010?\u001a\u00020\u00122\b\u0010>\u001a\u0004\u0018\u00010=HÖ\u0003¢\u0006\u0004\b?\u0010@R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010A\u001a\u0004\bB\u0010*\"\u0004\bC\u0010DR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010O\u001a\u0004\bT\u0010Q\"\u0004\bU\u0010SR$\u0010\f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010O\u001a\u0004\bV\u0010Q\"\u0004\bW\u0010SR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R0\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010\u0014\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010b\u001a\u0004\bg\u0010d\"\u0004\bh\u0010fR$\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010i\u001a\u0004\bj\u00109\"\u0004\b3\u0010k¨\u0006m"}, d2 = {"Lcom/go/disney/flutter/engines/AtHomeExploreEngine;", "Lcom/go/disney/flutter/engines/FlutterEngineBase;", "Lcom/go/disney/flutter/listeners/FlutterBaseListener;", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "flutterEngineManager", "Lcom/go/disney/flutter/utils/FlutterUtils;", "flutterUtils", "Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "flutterJsonMapper", "Lio/flutter/plugin/common/MethodChannel;", "nativeParameterChannel", "navigationChannel", "refreshChannel", "Lcom/go/disney/flutter/data/model/DclFlutterExploreData;", "exploreData", "", "", "journeyDashboardUrls", "", "didLoadExplore", "canRefreshExplore", "reservationId", "<init>", "(Lcom/go/disney/flutter/managers/FlutterEngineManager;Lcom/go/disney/flutter/utils/FlutterUtils;Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lcom/go/disney/flutter/data/model/DclFlutterExploreData;Ljava/util/Map;ZZLjava/lang/String;)V", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/flutter/view/DclFlutterViewModel;", "viewModel", "", "setupNativeParameterMethodChannelHandlers", "(Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;Lcom/go/disney/flutter/view/DclFlutterViewModel;)V", "setUpNavigationMethodChannelHandlers", "Lio/flutter/embedding/engine/FlutterEngine;", "engine", "setupMethodChannels", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "actionOnMenuItemTapped", "()V", "resetFlutterLoadExplore", "actionOnOthersMenuItemTapped", "setUpMenuAction", "getEngineFlutterManager", "()Lcom/go/disney/flutter/managers/FlutterEngineManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Landroid/app/Activity;", "activity", "setupMethodChannelsHandlers", "(Lcom/go/disney/flutter/view/DclFlutterViewModel;Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Landroid/app/Activity;)V", "popCurrentPage", "resetExplore", "setReservationId", "navigateToInitialPage", "refreshInitialPage", "disableTransitionAnimation", "initComponents", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "getFlutterEngineManager", "setFlutterEngineManager", "(Lcom/go/disney/flutter/managers/FlutterEngineManager;)V", "Lcom/go/disney/flutter/utils/FlutterUtils;", "getFlutterUtils", "()Lcom/go/disney/flutter/utils/FlutterUtils;", "setFlutterUtils", "(Lcom/go/disney/flutter/utils/FlutterUtils;)V", "Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "getFlutterJsonMapper", "()Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "setFlutterJsonMapper", "(Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;)V", "Lio/flutter/plugin/common/MethodChannel;", "getNativeParameterChannel", "()Lio/flutter/plugin/common/MethodChannel;", "setNativeParameterChannel", "(Lio/flutter/plugin/common/MethodChannel;)V", "getNavigationChannel", "setNavigationChannel", "getRefreshChannel", "setRefreshChannel", "Lcom/go/disney/flutter/data/model/DclFlutterExploreData;", "getExploreData", "()Lcom/go/disney/flutter/data/model/DclFlutterExploreData;", "setExploreData", "(Lcom/go/disney/flutter/data/model/DclFlutterExploreData;)V", "Ljava/util/Map;", "getJourneyDashboardUrls", "()Ljava/util/Map;", "setJourneyDashboardUrls", "(Ljava/util/Map;)V", "Z", "getDidLoadExplore", "()Z", "setDidLoadExplore", "(Z)V", "getCanRefreshExplore", "setCanRefreshExplore", "Ljava/lang/String;", "getReservationId", "(Ljava/lang/String;)V", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class AtHomeExploreEngine extends FlutterEngineBase implements FlutterBaseListener {
    private boolean canRefreshExplore;
    private boolean didLoadExplore;
    private DclFlutterExploreData exploreData;
    private FlutterEngineManager flutterEngineManager;
    private FlutterJsonMapper flutterJsonMapper;
    private FlutterUtils flutterUtils;
    private Map<String, String> journeyDashboardUrls;
    private MethodChannel nativeParameterChannel;
    private MethodChannel navigationChannel;
    private MethodChannel refreshChannel;
    private String reservationId;

    /* JADX INFO: compiled from: AtHomeExploreEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NativeParameterType.values().length];
            try {
                iArr[NativeParameterType.AUTH_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NativeParameterType.VALIDATE_TOKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NativeParameterType.RESERVATION_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NativeParameterType.AT_HOME_CONFIG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NativeParameterType.CORRELATION_ID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NativeParameterType.STATEROOMS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NativeParameterType.CONVERSATION_ID.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NativeParameterType.SHIP_NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[NativeParameterType.PROXY_SERVER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[NativeParameterType.PROXY_PORT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[NativeParameterType.DCL_CONFIG_PATH.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[NativeParameterType.DCL_BASE_URL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[NativeParameterType.CONTENT_BASE_URL.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[NativeParameterType.AT_HOME_STATE_ENGINE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[NativeParameterType.DELAY_TIME.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[NativeParameterType.MAX_AMOUNT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[NativeParameterType.CONNECT_MAX_TIME.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[NativeParameterType.CONTENT_PATH_URL.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void disableTransitionAnimation() {
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AtHomeExploreEngine)) {
            return false;
        }
        AtHomeExploreEngine atHomeExploreEngine = (AtHomeExploreEngine) other;
        return Intrinsics.areEqual(this.flutterEngineManager, atHomeExploreEngine.flutterEngineManager) && Intrinsics.areEqual(this.flutterUtils, atHomeExploreEngine.flutterUtils) && Intrinsics.areEqual(this.flutterJsonMapper, atHomeExploreEngine.flutterJsonMapper) && Intrinsics.areEqual(this.nativeParameterChannel, atHomeExploreEngine.nativeParameterChannel) && Intrinsics.areEqual(this.navigationChannel, atHomeExploreEngine.navigationChannel) && Intrinsics.areEqual(this.refreshChannel, atHomeExploreEngine.refreshChannel) && Intrinsics.areEqual(this.exploreData, atHomeExploreEngine.exploreData) && Intrinsics.areEqual(this.journeyDashboardUrls, atHomeExploreEngine.journeyDashboardUrls) && this.didLoadExplore == atHomeExploreEngine.didLoadExplore && this.canRefreshExplore == atHomeExploreEngine.canRefreshExplore && Intrinsics.areEqual(this.reservationId, atHomeExploreEngine.reservationId);
    }

    public int hashCode() {
        int iHashCode = this.flutterEngineManager.hashCode() * 31;
        FlutterUtils flutterUtils = this.flutterUtils;
        int iHashCode2 = (iHashCode + (flutterUtils == null ? 0 : flutterUtils.hashCode())) * 31;
        FlutterJsonMapper flutterJsonMapper = this.flutterJsonMapper;
        int iHashCode3 = (iHashCode2 + (flutterJsonMapper == null ? 0 : flutterJsonMapper.hashCode())) * 31;
        MethodChannel methodChannel = this.nativeParameterChannel;
        int iHashCode4 = (iHashCode3 + (methodChannel == null ? 0 : methodChannel.hashCode())) * 31;
        MethodChannel methodChannel2 = this.navigationChannel;
        int iHashCode5 = (iHashCode4 + (methodChannel2 == null ? 0 : methodChannel2.hashCode())) * 31;
        MethodChannel methodChannel3 = this.refreshChannel;
        int iHashCode6 = (iHashCode5 + (methodChannel3 == null ? 0 : methodChannel3.hashCode())) * 31;
        DclFlutterExploreData dclFlutterExploreData = this.exploreData;
        int iHashCode7 = (iHashCode6 + (dclFlutterExploreData == null ? 0 : dclFlutterExploreData.hashCode())) * 31;
        Map<String, String> map = this.journeyDashboardUrls;
        int iHashCode8 = (((((iHashCode7 + (map == null ? 0 : map.hashCode())) * 31) + Boolean.hashCode(this.didLoadExplore)) * 31) + Boolean.hashCode(this.canRefreshExplore)) * 31;
        String str = this.reservationId;
        return iHashCode8 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "AtHomeExploreEngine(flutterEngineManager=" + this.flutterEngineManager + ", flutterUtils=" + this.flutterUtils + ", flutterJsonMapper=" + this.flutterJsonMapper + ", nativeParameterChannel=" + this.nativeParameterChannel + ", navigationChannel=" + this.navigationChannel + ", refreshChannel=" + this.refreshChannel + ", exploreData=" + this.exploreData + ", journeyDashboardUrls=" + this.journeyDashboardUrls + ", didLoadExplore=" + this.didLoadExplore + ", canRefreshExplore=" + this.canRefreshExplore + ", reservationId=" + this.reservationId + ")";
    }

    public /* synthetic */ AtHomeExploreEngine(FlutterEngineManager flutterEngineManager, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper, MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, DclFlutterExploreData dclFlutterExploreData, Map map, boolean z, boolean z2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(flutterEngineManager, (i & 2) != 0 ? null : flutterUtils, (i & 4) != 0 ? null : flutterJsonMapper, (i & 8) != 0 ? null : methodChannel, (i & 16) != 0 ? null : methodChannel2, (i & 32) != 0 ? null : methodChannel3, (i & 64) != 0 ? null : dclFlutterExploreData, (i & 128) != 0 ? null : map, (i & 256) != 0 ? false : z, (i & 512) != 0 ? false : z2, (i & 1024) != 0 ? null : str);
    }

    public final void setFlutterUtils(FlutterUtils flutterUtils) {
        this.flutterUtils = flutterUtils;
    }

    public final void setFlutterJsonMapper(FlutterJsonMapper flutterJsonMapper) {
        this.flutterJsonMapper = flutterJsonMapper;
    }

    public final void setExploreData(DclFlutterExploreData dclFlutterExploreData) {
        this.exploreData = dclFlutterExploreData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public AtHomeExploreEngine(FlutterEngineManager flutterEngineManager, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper, MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, DclFlutterExploreData dclFlutterExploreData, Map<String, String> map, boolean z, boolean z2, String str) {
        super(null, null, null, null, null, null, 63, null);
        Intrinsics.checkNotNullParameter(flutterEngineManager, "flutterEngineManager");
        this.flutterEngineManager = flutterEngineManager;
        this.flutterUtils = flutterUtils;
        this.flutterJsonMapper = flutterJsonMapper;
        this.nativeParameterChannel = methodChannel;
        this.navigationChannel = methodChannel2;
        this.refreshChannel = methodChannel3;
        this.exploreData = dclFlutterExploreData;
        this.journeyDashboardUrls = map;
        this.didLoadExplore = z;
        this.canRefreshExplore = z2;
        this.reservationId = str;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setupMethodChannels(FlutterEngine engine) {
        BinaryMessenger binaryMessenger = setupCommonMethodChannels(engine);
        this.nativeParameterChannel = binaryMessenger != null ? new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/NativeParameter", StandardMethodCodec.INSTANCE, getTaskQueue()) : null;
        this.navigationChannel = binaryMessenger != null ? new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/Navigation", StandardMethodCodec.INSTANCE, getTaskQueue()) : null;
        this.refreshChannel = binaryMessenger != null ? new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/Refresh", StandardMethodCodec.INSTANCE, getTaskQueue()) : null;
        setOpenInBrowserChannel(binaryMessenger != null ? new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/OpenInBrowser", StandardMethodCodec.INSTANCE, getTaskQueue()) : null);
    }

    public final void actionOnMenuItemTapped() {
        setReservationId();
        boolean z = this.didLoadExplore;
        if (!z) {
            navigateToInitialPage();
            refreshInitialPage();
            this.didLoadExplore = true;
            this.canRefreshExplore = true;
            return;
        }
        if (z && this.canRefreshExplore) {
            navigateToInitialPage();
            refreshInitialPage();
        } else {
            this.canRefreshExplore = true;
        }
    }

    public final void resetFlutterLoadExplore() {
        this.canRefreshExplore = false;
        this.didLoadExplore = false;
    }

    public final void actionOnOthersMenuItemTapped() {
        if (this.didLoadExplore) {
            this.canRefreshExplore = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpMenuAction$lambda$5(AtHomeExploreEngine atHomeExploreEngine) {
        atHomeExploreEngine.actionOnMenuItemTapped();
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setUpMenuAction() {
        getAtHomeMenuHandler().addMenuAction("explore", new Function0() { // from class: com.go.disney.flutter.engines.AtHomeExploreEngine$$ExternalSyntheticLambda0
            public final Object invoke() {
                return AtHomeExploreEngine.setUpMenuAction$lambda$5(this.f$0);
            }
        });
        getAtHomeMenuHandler().addMenuAction("default", new Function0() { // from class: com.go.disney.flutter.engines.AtHomeExploreEngine$$ExternalSyntheticLambda1
            public final Object invoke() {
                return AtHomeExploreEngine.setUpMenuAction$lambda$6(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpMenuAction$lambda$6(AtHomeExploreEngine atHomeExploreEngine) {
        atHomeExploreEngine.actionOnOthersMenuItemTapped();
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    /* JADX INFO: renamed from: getEngineFlutterManager, reason: from getter */
    public FlutterEngineManager getFlutterEngineManager() {
        return this.flutterEngineManager;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setupMethodChannelsHandlers(DclFlutterViewModel viewModel, DclFlutterBaseFragment.DclFlutterFragmentListener listener, AuthenticationManager authenticationManager, Activity activity) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        setupCommonMethodChannelsHandlers(viewModel, listener);
        setupNativeParameterMethodChannelHandlers(listener, viewModel);
        setUpNavigationMethodChannelHandlers(listener, viewModel);
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void popCurrentPage() {
        MethodChannel methodChannel = this.navigationChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("popCurrentPage", (Object) null);
        }
    }

    public final void resetExplore() {
        navigateToInitialPage();
        this.didLoadExplore = true;
        this.canRefreshExplore = true;
    }

    public final void setReservationId() {
        String reservationId;
        Unit unit;
        String reservationId2;
        String str = this.reservationId;
        if (str != null) {
            DclFlutterExploreData dclFlutterExploreData = this.exploreData;
            if (dclFlutterExploreData == null || (reservationId2 = dclFlutterExploreData.getReservationId()) == null) {
                unit = null;
            } else {
                if (!Intrinsics.areEqual(reservationId2, str)) {
                    this.reservationId = reservationId2;
                    resetExplore();
                }
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        DclFlutterExploreData dclFlutterExploreData2 = this.exploreData;
        if (dclFlutterExploreData2 == null || (reservationId = dclFlutterExploreData2.getReservationId()) == null) {
            return;
        }
        this.reservationId = reservationId;
        Unit unit2 = Unit.INSTANCE;
    }

    public final void navigateToInitialPage() {
        MethodChannel methodChannel = this.navigationChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("popToHomePage", (Object) null);
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void refreshInitialPage() {
        MethodChannel methodChannel = this.refreshChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("refresh", (Object) null);
        }
    }

    @Override // com.go.disney.flutter.listeners.FlutterBaseListener
    public void initComponents() {
        FlutterUtils flutterUtils = this.flutterUtils;
        if (flutterUtils != null) {
            flutterUtils.initAtHomeSharePreferences();
        }
    }

    private final void setupNativeParameterMethodChannelHandlers(final DclFlutterBaseFragment.DclFlutterFragmentListener listener, final DclFlutterViewModel viewModel) {
        MethodChannel methodChannel = this.nativeParameterChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.AtHomeExploreEngine$$ExternalSyntheticLambda3
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    AtHomeExploreEngine.setupNativeParameterMethodChannelHandlers$lambda$14(this.f$0, listener, viewModel, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupNativeParameterMethodChannelHandlers$lambda$14(AtHomeExploreEngine atHomeExploreEngine, final DclFlutterBaseFragment.DclFlutterFragmentListener dclFlutterFragmentListener, final DclFlutterViewModel dclFlutterViewModel, MethodCall methodCall, final MethodChannel.Result result) {
        String proxyServer;
        String proxyPort;
        AtHomeStateEngine atHomeStateEngine;
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(methodCall.method, "nativeParameter")) {
            Object obj = methodCall.arguments;
            Unit state = null;
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                NativeParameterType nativeParameterTypeFromType = NativeParameterType.INSTANCE.fromType(str);
                if (nativeParameterTypeFromType != null) {
                    String str2 = "";
                    switch (WhenMappings.$EnumSwitchMapping$0[nativeParameterTypeFromType.ordinal()]) {
                        case 1:
                            if (dclFlutterFragmentListener != null) {
                                dclFlutterFragmentListener.getAuthToken(new AuthTokenListener() { // from class: com.go.disney.flutter.engines.AtHomeExploreEngine$setupNativeParameterMethodChannelHandlers$1$1$1$1
                                    @Override // com.go.disney.flutter.listeners.AuthTokenListener
                                    public void onAuthTokenReady(String token) {
                                        DclFlutterViewModel dclFlutterViewModel2 = dclFlutterViewModel;
                                        boolean zIsUserAuthenticated = dclFlutterFragmentListener.isUserAuthenticated();
                                        MethodChannel.Result result2 = result;
                                        Intrinsics.checkNotNull(result2);
                                        dclFlutterViewModel2.saveToken(zIsUserAuthenticated, token, result2);
                                    }
                                });
                                state = Unit.INSTANCE;
                            }
                            break;
                        case 2:
                            if (dclFlutterFragmentListener != null) {
                                dclFlutterFragmentListener.onFlutterFragmentResume();
                                state = Unit.INSTANCE;
                            }
                            result.success(String.valueOf(state));
                            state = Unit.INSTANCE;
                            break;
                        case 3:
                            DclFlutterExploreData dclFlutterExploreData = atHomeExploreEngine.exploreData;
                            result.success(dclFlutterExploreData != null ? dclFlutterExploreData.getReservationId() : null);
                            state = Unit.INSTANCE;
                            break;
                        case 4:
                            DclFlutterExploreData dclFlutterExploreData2 = atHomeExploreEngine.exploreData;
                            result.success(dclFlutterExploreData2 != null ? dclFlutterExploreData2.getAtHomeConfig() : null);
                            state = Unit.INSTANCE;
                            break;
                        case 5:
                            DclFlutterExploreData dclFlutterExploreData3 = atHomeExploreEngine.exploreData;
                            result.success(dclFlutterExploreData3 != null ? dclFlutterExploreData3.getCorrelationId() : null);
                            state = Unit.INSTANCE;
                            break;
                        case 6:
                            DclFlutterExploreData dclFlutterExploreData4 = atHomeExploreEngine.exploreData;
                            result.success(dclFlutterExploreData4 != null ? dclFlutterExploreData4.getStaterooms() : null);
                            state = Unit.INSTANCE;
                            break;
                        case 7:
                            DclFlutterExploreData dclFlutterExploreData5 = atHomeExploreEngine.exploreData;
                            result.success(dclFlutterExploreData5 != null ? dclFlutterExploreData5.getConversationId() : null);
                            state = Unit.INSTANCE;
                            break;
                        case 8:
                            DclFlutterExploreData dclFlutterExploreData6 = atHomeExploreEngine.exploreData;
                            result.success(dclFlutterExploreData6 != null ? dclFlutterExploreData6.getShipName() : null);
                            state = Unit.INSTANCE;
                            break;
                        case 9:
                            DclFlutterExploreData dclFlutterExploreData7 = atHomeExploreEngine.exploreData;
                            if (dclFlutterExploreData7 != null && (proxyServer = dclFlutterExploreData7.getProxyServer()) != null) {
                                str2 = proxyServer;
                            }
                            result.success(str2);
                            state = Unit.INSTANCE;
                            break;
                        case 10:
                            DclFlutterExploreData dclFlutterExploreData8 = atHomeExploreEngine.exploreData;
                            if (dclFlutterExploreData8 != null && (proxyPort = dclFlutterExploreData8.getProxyPort()) != null) {
                                str2 = proxyPort;
                            }
                            result.success(str2);
                            state = Unit.INSTANCE;
                            break;
                        case 11:
                            FlutterUtils flutterUtils = atHomeExploreEngine.flutterUtils;
                            result.success(flutterUtils != null ? flutterUtils.getUrlWithReservationIdExplore() : null);
                            state = Unit.INSTANCE;
                            break;
                        case 12:
                        case 13:
                            FlutterUtils flutterUtils2 = atHomeExploreEngine.flutterUtils;
                            result.success(flutterUtils2 != null ? flutterUtils2.getReservationBaseUrlFlutter() : null);
                            state = Unit.INSTANCE;
                            break;
                        case 14:
                            FlutterUtils flutterUtils3 = atHomeExploreEngine.flutterUtils;
                            if (flutterUtils3 != null && (atHomeStateEngine = flutterUtils3.getAtHomeStateEngine()) != null) {
                                state = atHomeStateEngine.getState();
                            }
                            result.success(state);
                            state = Unit.INSTANCE;
                            break;
                        case 15:
                            result.success("1000");
                            state = Unit.INSTANCE;
                            break;
                        case 16:
                            result.success("3");
                            state = Unit.INSTANCE;
                            break;
                        case 17:
                            result.success("10000");
                            state = Unit.INSTANCE;
                            break;
                        case 18:
                            FlutterUtils flutterUtils4 = atHomeExploreEngine.flutterUtils;
                            result.success(flutterUtils4 != null ? flutterUtils4.getUrlContentExplorePath() : null);
                            state = Unit.INSTANCE;
                            break;
                        default:
                            result.success("");
                            state = Unit.INSTANCE;
                            break;
                    }
                    if (state != null) {
                        return;
                    }
                }
                result.notImplemented();
                return;
            }
            return;
        }
        result.notImplemented();
    }

    private final void setUpNavigationMethodChannelHandlers(final DclFlutterBaseFragment.DclFlutterFragmentListener listener, final DclFlutterViewModel viewModel) {
        MethodChannel methodChannel = this.navigationChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.AtHomeExploreEngine$$ExternalSyntheticLambda2
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    AtHomeExploreEngine.setUpNavigationMethodChannelHandlers$lambda$16(viewModel, listener, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpNavigationMethodChannelHandlers$lambda$16(DclFlutterViewModel dclFlutterViewModel, DclFlutterBaseFragment.DclFlutterFragmentListener dclFlutterFragmentListener, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = methodCall.method;
        if (Intrinsics.areEqual(str, "deeplinkToNative")) {
            Object obj = methodCall.arguments;
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 == null || dclFlutterFragmentListener == null) {
                return;
            }
            Uri uri = Uri.parse(str2);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            dclFlutterFragmentListener.deeplinkWith(uri);
            return;
        }
        if (Intrinsics.areEqual(str, "setShouldHandleBackPress")) {
            Object obj2 = methodCall.arguments;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            dclFlutterViewModel.setHandleBackPress(((Boolean) obj2).booleanValue());
            return;
        }
        result.notImplemented();
    }
}
