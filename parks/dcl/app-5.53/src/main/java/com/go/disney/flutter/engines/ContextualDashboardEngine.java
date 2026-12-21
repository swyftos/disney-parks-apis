package com.go.disney.flutter.engines;

import android.app.Activity;
import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.flutter.data.NativeParameterType;
import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.data.model.FavoriteFlutterData;
import com.go.disney.flutter.data.model.MyPlansFlutterData;
import com.go.disney.flutter.data.sharedpreferences.ContextualDashboardPreferences;
import com.go.disney.flutter.helpers.DatabaseHelper;
import com.go.disney.flutter.listeners.ContextualDashboardListener;
import com.go.disney.flutter.managers.ChatManager;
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
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ContextualDashboardEngine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\bW\u0018\u0000 ¸\u00012\u00020\u00012\u00020\u0002:\u0002¸\u0001Bé\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001b\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010/\u001a\u00020(2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J!\u00105\u001a\u00020(2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020(H\u0002¢\u0006\u0004\b7\u0010*J\u000f\u00108\u001a\u00020(H\u0002¢\u0006\u0004\b8\u0010*J\u000f\u00109\u001a\u00020(H\u0002¢\u0006\u0004\b9\u0010*J\u0019\u0010:\u001a\u00020(2\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020(H\u0002¢\u0006\u0004\b<\u0010*J\u0019\u0010?\u001a\u00020(2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020(H\u0016¢\u0006\u0004\bA\u0010*J\u000f\u0010B\u001a\u00020\u0003H\u0016¢\u0006\u0004\bB\u0010CJ3\u0010H\u001a\u00020(2\u0006\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u0001012\b\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u0015\u0010K\u001a\u00020\u00192\u0006\u0010J\u001a\u00020\u0017¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020(H\u0016¢\u0006\u0004\bM\u0010*J\u000f\u0010N\u001a\u00020(H\u0016¢\u0006\u0004\bN\u0010*J\u000f\u0010O\u001a\u00020(H\u0016¢\u0006\u0004\bO\u0010*J\u000f\u0010P\u001a\u00020(H\u0016¢\u0006\u0004\bP\u0010*J\u0017\u0010S\u001a\u00020(2\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020(H\u0016¢\u0006\u0004\bU\u0010*J\u001d\u0010W\u001a\u00020(2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\bW\u0010XJ\u001d\u0010Y\u001a\u00020(2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001bH\u0016¢\u0006\u0004\bY\u0010XJ\u000f\u0010Z\u001a\u00020(H\u0016¢\u0006\u0004\bZ\u0010*J\u000f\u0010[\u001a\u00020(H\u0016¢\u0006\u0004\b[\u0010*J\u0017\u0010]\u001a\u00020(2\u0006\u0010\\\u001a\u00020\u0017H\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020(2\u0006\u0010_\u001a\u00020\u0019H\u0016¢\u0006\u0004\b`\u0010aJ\u0015\u0010c\u001a\b\u0012\u0004\u0012\u00020Q0bH\u0016¢\u0006\u0004\bc\u0010dJ\u001b\u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0bH\u0016¢\u0006\u0004\be\u0010dJ\u001b\u0010f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001b0bH\u0016¢\u0006\u0004\bf\u0010dJ\u0017\u0010h\u001a\u00020(2\u0006\u0010g\u001a\u00020\u0019H\u0016¢\u0006\u0004\bh\u0010aJ\u0015\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00190bH\u0016¢\u0006\u0004\bi\u0010dJ\r\u0010j\u001a\u00020(¢\u0006\u0004\bj\u0010*J\u000f\u0010k\u001a\u00020\rH\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020(H\u0016¢\u0006\u0004\bm\u0010*R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010n\u001a\u0004\bo\u0010C\"\u0004\bp\u0010qR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R#\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b\n\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R'\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\f\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R&\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u000e\u0010\u0086\u0001\u001a\u0005\b\u0087\u0001\u0010l\"\u0006\b\u0088\u0001\u0010\u0089\u0001R)\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0010\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R)\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0011\u0010\u008a\u0001\u001a\u0006\b\u008f\u0001\u0010\u008c\u0001\"\u0006\b\u0090\u0001\u0010\u008e\u0001R)\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0012\u0010\u008a\u0001\u001a\u0006\b\u0091\u0001\u0010\u008c\u0001\"\u0006\b\u0092\u0001\u0010\u008e\u0001R)\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0013\u0010\u008a\u0001\u001a\u0006\b\u0093\u0001\u0010\u008c\u0001\"\u0006\b\u0094\u0001\u0010\u008e\u0001R)\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0014\u0010\u008a\u0001\u001a\u0006\b\u0095\u0001\u0010\u008c\u0001\"\u0006\b\u0096\u0001\u0010\u008e\u0001R)\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0015\u0010\u008a\u0001\u001a\u0006\b\u0097\u0001\u0010\u008c\u0001\"\u0006\b\u0098\u0001\u0010\u008e\u0001R)\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0016\u0010\u008a\u0001\u001a\u0006\b\u0099\u0001\u0010\u008c\u0001\"\u0006\b\u009a\u0001\u0010\u008e\u0001R(\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0018\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0005\b\u009e\u0001\u0010^R)\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001a\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R.\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0005\b§\u0001\u0010XR.\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001f\u0010¤\u0001\u001a\u0006\b¨\u0001\u0010¦\u0001\"\u0005\b©\u0001\u0010XR,\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190 8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b!\u0010ª\u0001\u001a\u0005\b!\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R'\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b#\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R'\u0010%\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b%\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001¨\u0006¹\u0001"}, d2 = {"Lcom/go/disney/flutter/engines/ContextualDashboardEngine;", "Lcom/go/disney/flutter/engines/FlutterEngineBase;", "Lcom/go/disney/flutter/listeners/ContextualDashboardListener;", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "flutterEngineManager", "Lcom/go/disney/flutter/managers/ChatManager;", "chatManager", "Lcom/go/disney/flutter/helpers/DatabaseHelper;", "dclDatabaseHelper", "Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "flutterJsonMapper", "Lcom/go/disney/flutter/utils/FlutterUtils;", "flutterUtils", "Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;", "contextualDashboardPreferences", "Lio/flutter/plugin/common/MethodChannel;", "nativeParameterChannel", "navigationChannel", "shipTimeChannel", "chatInfoChannel", "spotlightAtSeaChannel", "pageUpdateChannel", "myPlansChannel", "", "shiptime", "", "shipTimeStatus", "", "Lcom/go/disney/disneycruise/onboard/content/feature/spotlight/vo/SpotlightItem;", "spotlightItems", "Lcom/go/disney/flutter/data/model/MyPlansFlutterData;", "itineraryItems", "Landroidx/lifecycle/MutableLiveData;", "isShowErrorBanner", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "voyageStateManager", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "<init>", "(Lcom/go/disney/flutter/managers/FlutterEngineManager;Lcom/go/disney/flutter/managers/ChatManager;Lcom/go/disney/flutter/helpers/DatabaseHelper;Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;Lcom/go/disney/flutter/utils/FlutterUtils;Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Landroidx/lifecycle/MutableLiveData;Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "", "setupNativeParameterChannel", "()V", "Lcom/go/disney/flutter/data/NativeParameterType;", "type", "Lio/flutter/plugin/common/MethodChannel$Result;", "result", "handleNativeParameterType", "(Lcom/go/disney/flutter/data/NativeParameterType;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/flutter/view/DclFlutterViewModel;", "viewModel", "setupNavigationChannel", "(Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;Lcom/go/disney/flutter/view/DclFlutterViewModel;)V", "setupShipTimeChannel", "setupChatInfoChannel", "setupSpotlightAtSeaChannel", "setupMyPlansChannel", "(Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;)V", "setupUpdatePageChannel", "Lio/flutter/embedding/engine/FlutterEngine;", "engine", "setupMethodChannels", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "setUpMenuAction", "getEngineFlutterManager", "()Lcom/go/disney/flutter/managers/FlutterEngineManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Landroid/app/Activity;", "activity", "setupMethodChannelsHandlers", "(Lcom/go/disney/flutter/view/DclFlutterViewModel;Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Landroid/app/Activity;)V", "planId", "searchAndChangeLikedItems", "(Ljava/lang/String;)Z", "popCurrentPage", "refreshInitialPage", "nativeReady", "initComponents", "", "messages", "updateChatMessages", "(I)V", "updateMyPlansData", "list", "updateSpotlight", "(Ljava/util/List;)V", "updateItinerary", "updateMyPlansUi", "updateSpotlightUi", "time", "updateTime", "(Ljava/lang/String;)V", "state", "updateTimeState", "(Z)V", "Landroidx/lifecycle/LiveData;", "getChatCount", "()Landroidx/lifecycle/LiveData;", "getSpotlightItemsListLiveData", "getItineraryItemsListLiveData", "showBanner", "updateIsShowBanner", "getIsShowBanner", "updateSpotlightData", "getContextualDashboardSharedPreferences", "()Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;", "disableTransitionAnimation", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "getFlutterEngineManager", "setFlutterEngineManager", "(Lcom/go/disney/flutter/managers/FlutterEngineManager;)V", "Lcom/go/disney/flutter/managers/ChatManager;", "getChatManager", "()Lcom/go/disney/flutter/managers/ChatManager;", "setChatManager", "(Lcom/go/disney/flutter/managers/ChatManager;)V", "Lcom/go/disney/flutter/helpers/DatabaseHelper;", "getDclDatabaseHelper", "()Lcom/go/disney/flutter/helpers/DatabaseHelper;", "setDclDatabaseHelper", "(Lcom/go/disney/flutter/helpers/DatabaseHelper;)V", "Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "getFlutterJsonMapper", "()Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "setFlutterJsonMapper", "(Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;)V", "Lcom/go/disney/flutter/utils/FlutterUtils;", "getFlutterUtils", "()Lcom/go/disney/flutter/utils/FlutterUtils;", "setFlutterUtils", "(Lcom/go/disney/flutter/utils/FlutterUtils;)V", "Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;", "getContextualDashboardPreferences", "setContextualDashboardPreferences", "(Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;)V", "Lio/flutter/plugin/common/MethodChannel;", "getNativeParameterChannel", "()Lio/flutter/plugin/common/MethodChannel;", "setNativeParameterChannel", "(Lio/flutter/plugin/common/MethodChannel;)V", "getNavigationChannel", "setNavigationChannel", "getShipTimeChannel", "setShipTimeChannel", "getChatInfoChannel", "setChatInfoChannel", "getSpotlightAtSeaChannel", "setSpotlightAtSeaChannel", "getPageUpdateChannel", "setPageUpdateChannel", "getMyPlansChannel", "setMyPlansChannel", "Ljava/lang/String;", "getShiptime", "()Ljava/lang/String;", "setShiptime", "Ljava/lang/Boolean;", "getShipTimeStatus", "()Ljava/lang/Boolean;", "setShipTimeStatus", "(Ljava/lang/Boolean;)V", "Ljava/util/List;", "getSpotlightItems", "()Ljava/util/List;", "setSpotlightItems", "getItineraryItems", "setItineraryItems", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "setShowErrorBanner", "(Landroidx/lifecycle/MutableLiveData;)V", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "getVoyageStateManager", "()Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "setVoyageStateManager", "(Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;)V", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "getRemoteConfig", "()Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "setRemoteConfig", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nContextualDashboardEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextualDashboardEngine.kt\ncom/go/disney/flutter/engines/ContextualDashboardEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,478:1\n1#2:479\n29#3:480\n*S KotlinDebug\n*F\n+ 1 ContextualDashboardEngine.kt\ncom/go/disney/flutter/engines/ContextualDashboardEngine\n*L\n240#1:480\n*E\n"})
public final class ContextualDashboardEngine extends FlutterEngineBase implements ContextualDashboardListener {
    private MethodChannel chatInfoChannel;
    private ChatManager chatManager;
    private ContextualDashboardPreferences contextualDashboardPreferences;
    private DatabaseHelper dclDatabaseHelper;
    private FlutterEngineManager flutterEngineManager;
    private FlutterJsonMapper flutterJsonMapper;
    private FlutterUtils flutterUtils;
    private MutableLiveData<Boolean> isShowErrorBanner;
    private List<MyPlansFlutterData> itineraryItems;
    private MethodChannel myPlansChannel;
    private MethodChannel nativeParameterChannel;
    private MethodChannel navigationChannel;
    private MethodChannel pageUpdateChannel;
    private RemoteConfig remoteConfig;
    private MethodChannel shipTimeChannel;
    private Boolean shipTimeStatus;
    private String shiptime;
    private MethodChannel spotlightAtSeaChannel;
    private List<? extends SpotlightItem> spotlightItems;
    private VoyageStateManager voyageStateManager;

    /* JADX INFO: compiled from: ContextualDashboardEngine.kt */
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
                iArr[NativeParameterType.PROXY_SERVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NativeParameterType.PROXY_PORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NativeParameterType.DCL_CONFIG_PATH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NativeParameterType.DCL_BASE_URL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NativeParameterType.DELAY_TIME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NativeParameterType.MAX_AMOUNT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NativeParameterType.CONNECT_MAX_TIME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[NativeParameterType.CORRELATION_ID.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[NativeParameterType.CONVERSATION_ID.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[NativeParameterType.STATEROOMS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[NativeParameterType.APP_VERSION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[NativeParameterType.SYSTEM_DATE_OVERRIDE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[NativeParameterType.VOYAGE_NUMBER.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[NativeParameterType.VOYAGE_STATUS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[NativeParameterType.GENERIC_SDUI_ENDPOINT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void disableTransitionAnimation() {
    }

    public /* synthetic */ ContextualDashboardEngine(FlutterEngineManager flutterEngineManager, ChatManager chatManager, DatabaseHelper databaseHelper, FlutterJsonMapper flutterJsonMapper, FlutterUtils flutterUtils, ContextualDashboardPreferences contextualDashboardPreferences, MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, MethodChannel methodChannel4, MethodChannel methodChannel5, MethodChannel methodChannel6, MethodChannel methodChannel7, String str, Boolean bool, List list, List list2, MutableLiveData mutableLiveData, VoyageStateManager voyageStateManager, RemoteConfig remoteConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(flutterEngineManager, chatManager, databaseHelper, flutterJsonMapper, flutterUtils, contextualDashboardPreferences, (i & 64) != 0 ? null : methodChannel, (i & 128) != 0 ? null : methodChannel2, (i & 256) != 0 ? null : methodChannel3, (i & 512) != 0 ? null : methodChannel4, (i & 1024) != 0 ? null : methodChannel5, (i & 2048) != 0 ? null : methodChannel6, (i & 4096) != 0 ? null : methodChannel7, (i & 8192) != 0 ? null : str, (i & 16384) != 0 ? null : bool, (32768 & i) != 0 ? null : list, (65536 & i) != 0 ? null : list2, (i & 131072) != 0 ? new MutableLiveData(Boolean.FALSE) : mutableLiveData, voyageStateManager, remoteConfig);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ContextualDashboardEngine(FlutterEngineManager flutterEngineManager, ChatManager chatManager, DatabaseHelper databaseHelper, FlutterJsonMapper flutterJsonMapper, FlutterUtils flutterUtils, ContextualDashboardPreferences contextualDashboardPreferences, MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, MethodChannel methodChannel4, MethodChannel methodChannel5, MethodChannel methodChannel6, MethodChannel methodChannel7, String str, Boolean bool, List<? extends SpotlightItem> list, List<MyPlansFlutterData> list2, MutableLiveData<Boolean> mutableLiveData, VoyageStateManager voyageStateManager, RemoteConfig remoteConfig) {
        super(null, null, null, null, null, null, 63, null);
        Intrinsics.checkNotNullParameter(flutterEngineManager, "flutterEngineManager");
        Intrinsics.checkNotNullParameter(chatManager, "chatManager");
        Intrinsics.checkNotNullParameter(databaseHelper, "dclDatabaseHelper");
        Intrinsics.checkNotNullParameter(flutterJsonMapper, "flutterJsonMapper");
        Intrinsics.checkNotNullParameter(flutterUtils, "flutterUtils");
        Intrinsics.checkNotNullParameter(contextualDashboardPreferences, "contextualDashboardPreferences");
        Intrinsics.checkNotNullParameter(mutableLiveData, "isShowErrorBanner");
        Intrinsics.checkNotNullParameter(voyageStateManager, "voyageStateManager");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        this.flutterEngineManager = flutterEngineManager;
        this.chatManager = chatManager;
        this.dclDatabaseHelper = databaseHelper;
        this.flutterJsonMapper = flutterJsonMapper;
        this.flutterUtils = flutterUtils;
        this.contextualDashboardPreferences = contextualDashboardPreferences;
        this.nativeParameterChannel = methodChannel;
        this.navigationChannel = methodChannel2;
        this.shipTimeChannel = methodChannel3;
        this.chatInfoChannel = methodChannel4;
        this.spotlightAtSeaChannel = methodChannel5;
        this.pageUpdateChannel = methodChannel6;
        this.myPlansChannel = methodChannel7;
        this.shiptime = str;
        this.shipTimeStatus = bool;
        this.spotlightItems = list;
        this.itineraryItems = list2;
        this.isShowErrorBanner = mutableLiveData;
        this.voyageStateManager = voyageStateManager;
        this.remoteConfig = remoteConfig;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setupMethodChannels(FlutterEngine engine) {
        BinaryMessenger binaryMessenger = setupCommonMethodChannels(engine);
        if (binaryMessenger != null) {
            StandardMethodCodec standardMethodCodec = StandardMethodCodec.INSTANCE;
            this.nativeParameterChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/NativeParameter", standardMethodCodec, getTaskQueue());
            this.navigationChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/Navigation", standardMethodCodec, getTaskQueue());
            this.shipTimeChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/ShipTime", standardMethodCodec, getTaskQueue());
            this.chatInfoChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/ChatInfo", standardMethodCodec, getTaskQueue());
            this.spotlightAtSeaChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/SpotlightAtSea", standardMethodCodec, getTaskQueue());
            this.pageUpdateChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/PageUpdate", standardMethodCodec, getTaskQueue());
            this.myPlansChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/MyPlans", standardMethodCodec, getTaskQueue());
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setUpMenuAction() {
        getAtHomeMenuHandler().addMenuAction("home", new Function0() { // from class: com.go.disney.flutter.engines.ContextualDashboardEngine$$ExternalSyntheticLambda6
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        getAtHomeMenuHandler().addMenuAction("default", new Function0() { // from class: com.go.disney.flutter.engines.ContextualDashboardEngine$$ExternalSyntheticLambda7
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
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
        setupNativeParameterChannel();
        setupNavigationChannel(listener, viewModel);
        setupShipTimeChannel();
        setupChatInfoChannel();
        setupSpotlightAtSeaChannel();
        setupMyPlansChannel(listener);
        setupUpdatePageChannel();
    }

    private final void setupNativeParameterChannel() {
        MethodChannel methodChannel = this.nativeParameterChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.ContextualDashboardEngine$$ExternalSyntheticLambda0
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    ContextualDashboardEngine.setupNativeParameterChannel$lambda$6(this.f$0, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupNativeParameterChannel$lambda$6(ContextualDashboardEngine contextualDashboardEngine, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(methodCall.method, "nativeParameter")) {
            Object obj = methodCall.arguments;
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                NativeParameterType nativeParameterTypeFromType = NativeParameterType.INSTANCE.fromType(str);
                if (nativeParameterTypeFromType != null) {
                    contextualDashboardEngine.handleNativeParameterType(nativeParameterTypeFromType, result);
                    return;
                } else {
                    result.notImplemented();
                    return;
                }
            }
            return;
        }
        result.notImplemented();
    }

    private final void handleNativeParameterType(NativeParameterType type, MethodChannel.Result result) {
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                result.success(this.flutterUtils.getAuthTokenOnboard());
                break;
            case 2:
                String proxyIP = getFlutterProxyConfigurations().getProxyIP();
                if (Intrinsics.areEqual(proxyIP, "0")) {
                    proxyIP = null;
                }
                result.success(proxyIP != null ? proxyIP : "");
                break;
            case 3:
                result.success(String.valueOf(getFlutterProxyConfigurations().getProxyPort()));
                break;
            case 4:
                result.success(this.flutterUtils.getDashboardEndpointFlutter());
                break;
            case 5:
                result.success(this.flutterUtils.getBaseUrlFlutter());
                break;
            case 6:
                result.success(this.flutterUtils.getRequestRetryDelayFlutter());
                break;
            case 7:
                result.success(this.flutterUtils.getRequestRetryAttempsFlutter());
                break;
            case 8:
                result.success(this.flutterUtils.getHttpRequestConnectionTimeoutFlutter());
                break;
            case 9:
                result.success(this.flutterUtils.getCorrelationId());
                break;
            case 10:
                result.success(this.flutterUtils.getConversationId());
                break;
            case 11:
                result.success(this.flutterUtils.getStateroom());
                break;
            case 12:
                result.success(this.flutterUtils.getAppVersion());
                break;
            case 13:
                if (this.flutterUtils.isContextualDashboardDateOverride()) {
                    result.success(this.flutterUtils.getContextualDashboardDateOverride());
                } else {
                    result.success("");
                }
                break;
            case 14:
                result.success(this.flutterUtils.getVoyageNumber());
                break;
            case 15:
                result.success(this.voyageStateManager.getState().toString());
                break;
            case 16:
                result.success(this.flutterUtils.getGenericSDUIEndpoint());
                break;
            default:
                result.success("");
                break;
        }
    }

    private final void setupNavigationChannel(final DclFlutterBaseFragment.DclFlutterFragmentListener listener, final DclFlutterViewModel viewModel) {
        MethodChannel methodChannel = this.navigationChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.ContextualDashboardEngine$$ExternalSyntheticLambda8
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    ContextualDashboardEngine.setupNavigationChannel$lambda$8(listener, viewModel, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupNavigationChannel$lambda$8(DclFlutterBaseFragment.DclFlutterFragmentListener dclFlutterFragmentListener, DclFlutterViewModel dclFlutterViewModel, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = methodCall.method;
        if (Intrinsics.areEqual(str, "deeplinkToNative")) {
            Object obj = methodCall.arguments;
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 != null) {
                if (StringsKt.contains$default(str2, "product-spa", false, 2, (Object) null)) {
                    str2 = str2 + "&requestCode=103";
                }
                if (dclFlutterFragmentListener != null) {
                    dclFlutterFragmentListener.deeplinkWith(Uri.parse(str2));
                    return;
                }
                return;
            }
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

    private final void setupShipTimeChannel() {
        MethodChannel methodChannel = this.shipTimeChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.ContextualDashboardEngine$$ExternalSyntheticLambda2
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    ContextualDashboardEngine.setupShipTimeChannel$lambda$9(this.f$0, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupShipTimeChannel$lambda$9(ContextualDashboardEngine contextualDashboardEngine, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(methodCall.method, "shipTimeData")) {
            HashMap map = new HashMap();
            map.put("time", contextualDashboardEngine.shiptime);
            map.put(AnalyticsConstants.WEB_FLOW_ERROR, contextualDashboardEngine.shipTimeStatus);
            result.success(map);
            return;
        }
        result.notImplemented();
    }

    private final void setupChatInfoChannel() {
        MethodChannel methodChannel = this.chatInfoChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.ContextualDashboardEngine$$ExternalSyntheticLambda3
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    ContextualDashboardEngine.setupChatInfoChannel$lambda$10(this.f$0, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupChatInfoChannel$lambda$10(ContextualDashboardEngine contextualDashboardEngine, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(methodCall.method, "requestChatCount")) {
            result.success(MapsKt.hashMapOf(new Pair[]{TuplesKt.to("count", contextualDashboardEngine.chatManager.getChatNotificationCounterLiveData().getValue())}));
        } else {
            result.notImplemented();
        }
    }

    private final void setupSpotlightAtSeaChannel() {
        MethodChannel methodChannel = this.spotlightAtSeaChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.ContextualDashboardEngine$$ExternalSyntheticLambda1
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    ContextualDashboardEngine.setupSpotlightAtSeaChannel$lambda$12(this.f$0, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupSpotlightAtSeaChannel$lambda$12(ContextualDashboardEngine contextualDashboardEngine, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(methodCall.method, "spotlightRequest")) {
            List<? extends SpotlightItem> list = contextualDashboardEngine.spotlightItems;
            result.success(list != null ? contextualDashboardEngine.flutterJsonMapper.spotlightItemToJson(list) : null);
        } else {
            result.notImplemented();
        }
    }

    private final void setupMyPlansChannel(final DclFlutterBaseFragment.DclFlutterFragmentListener listener) {
        MethodChannel methodChannel = this.myPlansChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.ContextualDashboardEngine$$ExternalSyntheticLambda5
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    ContextualDashboardEngine.setupMyPlansChannel$lambda$17(this.f$0, listener, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupMyPlansChannel$lambda$17(final ContextualDashboardEngine contextualDashboardEngine, DclFlutterBaseFragment.DclFlutterFragmentListener dclFlutterFragmentListener, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = methodCall.method;
        if (Intrinsics.areEqual(str, "requestMyPlansData")) {
            List<MyPlansFlutterData> list = contextualDashboardEngine.itineraryItems;
            result.success(list != null ? contextualDashboardEngine.flutterJsonMapper.itineraryItemToJson(list) : null);
            return;
        }
        if (Intrinsics.areEqual(str, "favoriteIconTapped")) {
            Object obj = methodCall.arguments;
            final HashMap map = obj instanceof HashMap ? (HashMap) obj : null;
            if (Intrinsics.areEqual(contextualDashboardEngine.flutterUtils.shouldShowRemovePlanDialog(), Boolean.TRUE)) {
                contextualDashboardEngine.flutterUtils.setShowRemovePlanDialog(false);
                if (dclFlutterFragmentListener != null) {
                    dclFlutterFragmentListener.showMyPlansFavoriteAlertDialog(new Function0() { // from class: com.go.disney.flutter.engines.ContextualDashboardEngine$$ExternalSyntheticLambda9
                        public final Object invoke() {
                            return ContextualDashboardEngine.setupMyPlansChannel$lambda$17$lambda$14(this.f$0, map);
                        }
                    }, new Function0() { // from class: com.go.disney.flutter.engines.ContextualDashboardEngine$$ExternalSyntheticLambda10
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    }, new Function0() { // from class: com.go.disney.flutter.engines.ContextualDashboardEngine$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return ContextualDashboardEngine.setupMyPlansChannel$lambda$17$lambda$16(this.f$0);
                        }
                    });
                    return;
                }
                return;
            }
            contextualDashboardEngine.searchAndChangeLikedItems(String.valueOf(map != null ? map.get(AnalyticsConstants.EVENT_ID) : null));
            contextualDashboardEngine.updateMyPlansUi();
            return;
        }
        result.notImplemented();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupMyPlansChannel$lambda$17$lambda$14(ContextualDashboardEngine contextualDashboardEngine, HashMap map) {
        contextualDashboardEngine.searchAndChangeLikedItems(String.valueOf(map != null ? map.get(AnalyticsConstants.EVENT_ID) : null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupMyPlansChannel$lambda$17$lambda$16(ContextualDashboardEngine contextualDashboardEngine) {
        contextualDashboardEngine.updateMyPlansUi();
        return Unit.INSTANCE;
    }

    private final void setupUpdatePageChannel() {
        MethodChannel methodChannel = this.pageUpdateChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.ContextualDashboardEngine$$ExternalSyntheticLambda4
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    ContextualDashboardEngine.setupUpdatePageChannel$lambda$18(this.f$0, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupUpdatePageChannel$lambda$18(ContextualDashboardEngine contextualDashboardEngine, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(methodCall.method, "showErrorBanner")) {
            contextualDashboardEngine.isShowErrorBanner.postValue(Boolean.TRUE);
        }
    }

    public final boolean searchAndChangeLikedItems(String planId) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        List<MyPlansFlutterData> list = this.itineraryItems;
        List<MyPlansFlutterData> list2 = list != null ? CollectionsKt.toList(list) : null;
        if (list2 != null) {
            for (MyPlansFlutterData myPlansFlutterData : list2) {
                if (Intrinsics.areEqual(myPlansFlutterData.getId(), planId)) {
                    FavoriteFlutterData favorite = myPlansFlutterData.getFavorite();
                    if (favorite != null ? Intrinsics.areEqual(favorite.getLiked(), Boolean.TRUE) : false) {
                        this.dclDatabaseHelper.removeFavoritePlan(myPlansFlutterData.getScheduleId());
                        return false;
                    }
                }
                if (Intrinsics.areEqual(myPlansFlutterData.getId(), planId)) {
                    FavoriteFlutterData favorite2 = myPlansFlutterData.getFavorite();
                    if (favorite2 != null ? Intrinsics.areEqual(favorite2.getLiked(), Boolean.FALSE) : false) {
                        try {
                            this.dclDatabaseHelper.addFavoritePlan(myPlansFlutterData.getScheduleId());
                            return true;
                        } catch (Exception unused) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void popCurrentPage() {
        MethodChannel methodChannel = this.navigationChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("popCurrentPage", (Object) null);
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void refreshInitialPage() {
        this.contextualDashboardPreferences.setIsPendingV2(false);
        MethodChannel methodChannel = this.pageUpdateChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("updateReady", (Object) null);
        }
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public void nativeReady() {
        MethodChannel methodChannel = this.pageUpdateChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("nativeInitialized", (Object) null);
        }
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public void initComponents() {
        this.chatManager.setUpChat();
        this.dclDatabaseHelper.getSpotLightItems();
        this.dclDatabaseHelper.getItineraryItems(this.remoteConfig);
        this.flutterUtils.initAppControlPreference();
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public void updateChatMessages(int messages) {
        MethodChannel methodChannel = this.chatInfoChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("updateChatCount", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("count", Integer.valueOf(messages))}));
        }
    }

    public void updateMyPlansData() {
        MethodChannel methodChannel = this.myPlansChannel;
        if (methodChannel != null) {
            List<MyPlansFlutterData> list = this.itineraryItems;
            methodChannel.invokeMethod("myPlansDataUpdated", list != null ? this.flutterJsonMapper.itineraryItemToJson(list) : null);
        }
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public void updateSpotlight(List<? extends SpotlightItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<? extends SpotlightItem> list2 = this.spotlightItems;
        if (list2 == null) {
            this.spotlightItems = list;
        } else {
            if (Intrinsics.areEqual(list2, list)) {
                return;
            }
            this.spotlightItems = list;
            updateSpotlightData();
        }
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public void updateItinerary(List<MyPlansFlutterData> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.itineraryItems = list;
        updateMyPlansData();
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public void updateMyPlansUi() {
        this.dclDatabaseHelper.getItineraryItems(this.remoteConfig);
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public void updateSpotlightUi() {
        this.dclDatabaseHelper.getSpotLightItems();
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public void updateTime(String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        if (this.flutterUtils.isContextualDashboardDateOverride()) {
            this.shiptime = this.flutterUtils.getContextualDashboardDateTimeOverride();
        } else {
            this.shiptime = time;
        }
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public void updateTimeState(boolean state) {
        this.shipTimeStatus = Boolean.valueOf(state);
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public LiveData<Integer> getChatCount() {
        return this.chatManager.getChatNotificationCounterLiveData();
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public LiveData<List<SpotlightItem>> getSpotlightItemsListLiveData() {
        return this.dclDatabaseHelper.getSpotlightItemsList();
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public LiveData<List<MyPlansFlutterData>> getItineraryItemsListLiveData() {
        return this.dclDatabaseHelper.getItineraryItemsList();
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public void updateIsShowBanner(boolean showBanner) {
        this.isShowErrorBanner.setValue(Boolean.valueOf(showBanner));
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    public LiveData<Boolean> getIsShowBanner() {
        return this.isShowErrorBanner;
    }

    public final void updateSpotlightData() {
        MethodChannel methodChannel = this.spotlightAtSeaChannel;
        if (methodChannel != null) {
            List<? extends SpotlightItem> list = this.spotlightItems;
            methodChannel.invokeMethod("spotlightRequest", list != null ? this.flutterJsonMapper.spotlightItemToJson(list) : null);
        }
    }

    @Override // com.go.disney.flutter.listeners.ContextualDashboardListener
    /* JADX INFO: renamed from: getContextualDashboardSharedPreferences, reason: from getter */
    public ContextualDashboardPreferences getContextualDashboardPreferences() {
        return this.contextualDashboardPreferences;
    }
}
