package com.disney.wdpro.eservices_ui.olci.ui.screens;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.AddressCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CardButtonsCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CardStatusCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopiesCommons;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CreditCardContainer;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.MainScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicyCardCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsCopiesCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortMessagingCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestCardCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.TermsAndConditionsCopies;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInArguments;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainScreenCardsCopies;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainScreenCopies;
import com.disney.wdpro.eservices_ui.olci.ui.activities.DPayProcessBridge;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.cards.CheckInArrivalTimeCardKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButtonKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCardKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBannerKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInLottieLoaderKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInStatusHeaderKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTermsKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextFieldKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBarKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.InfoDisplayUtilsKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.LocalViewModelFactoryKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainError;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainErrorType;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainState;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.OlciAddCreditCardError;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.OlciAddCreditCardState;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import com.disney.wdpro.eservices_ui.olci.utils.StringUtils;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import i1.gf;
import i1.jb;
import i1.jg;
import i1.se;
import i1.te;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aÞ\u0001\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00050\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aâ\u0001\u0010\u001f\u001a\u00020\u0005*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00050\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 \u001aË\u0001\u0010-\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b-\u0010.\u001a#\u00103\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010/2\b\u00102\u001a\u0004\u0018\u000101H\u0007¢\u0006\u0004\b3\u00104\u001aG\u00109\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010/2\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\b\b\u0002\u00107\u001a\u00020\u000f2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b9\u0010:\u001a=\u0010;\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\b\b\u0002\u00107\u001a\u00020\u000f2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b;\u0010<\u001aC\u0010D\u001a\u00020\u00052\u0006\u0010>\u001a\u00020=2\b\u0010@\u001a\u0004\u0018\u00010?2\b\u0010B\u001a\u0004\u0018\u00010A2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010C\u001a\u0004\u0018\u00010*H\u0003¢\u0006\u0004\bD\u0010E\u001a8\u0010K\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\u000f2\u0017\u0010J\u001a\u0013\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0002\bIH\u0007¢\u0006\u0004\bK\u0010L\u001aC\u0010R\u001a\u00020\u00052\u0006\u0010N\u001a\u00020M2\b\u0010P\u001a\u0004\u0018\u00010O2\b\u0010Q\u001a\u0004\u0018\u00010A2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010C\u001a\u0004\u0018\u00010*H\u0003¢\u0006\u0004\bR\u0010S\u001aQ\u0010W\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u000f2\u0017\u0010U\u001a\u0013\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0002\bI2\u0006\u0010V\u001a\u00020\u000f2\u0017\u0010J\u001a\u0013\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0002\bIH\u0007¢\u0006\u0004\bW\u0010X\u001aC\u0010]\u001a\u00020\u00052\u0006\u0010Z\u001a\u00020Y2\b\u0010\\\u001a\u0004\u0018\u00010[2\b\u0010B\u001a\u0004\u0018\u00010A2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010C\u001a\u0004\u0018\u00010*H\u0007¢\u0006\u0004\b]\u0010^\u001a8\u0010_\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u000f2\u0006\u0010V\u001a\u00020\u000f2\u0017\u0010J\u001a\u0013\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0002\bIH\u0007¢\u0006\u0004\b_\u0010L\u001aK\u0010d\u001a\u00020\u00052\u0006\u0010a\u001a\u00020`2\b\u0010c\u001a\u0004\u0018\u00010b2\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010,\u001a\u00020\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010C\u001a\u0004\u0018\u00010*H\u0007¢\u0006\u0004\bd\u0010e\u001a8\u0010f\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u000f2\u0006\u0010V\u001a\u00020\u000f2\u0017\u0010J\u001a\u0013\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0002\bIH\u0007¢\u0006\u0004\bf\u0010L\u001a9\u0010k\u001a\u00020\u00052\u0006\u0010g\u001a\u00020\u000f2\u0006\u0010h\u001a\u00020\u000f2\u0006\u0010i\u001a\u00020\u000f2\u0006\u0010j\u001a\u00020\u000f2\b\u0010C\u001a\u0004\u0018\u00010*H\u0003¢\u0006\u0004\bk\u0010l\u001aQ\u0010s\u001a\u00020\u00052\u0006\u0010n\u001a\u00020m2\b\u0010p\u001a\u0004\u0018\u00010o2\b\u0010r\u001a\u0004\u0018\u00010q2\b\u0010B\u001a\u0004\u0018\u00010A2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\bs\u0010t\u001a8\u0010u\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u000f2\u0006\u0010V\u001a\u00020\u000f2\u0017\u0010J\u001a\u0013\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0002\bIH\u0007¢\u0006\u0004\bu\u0010L\u001a8\u0010v\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u000f2\u0006\u0010V\u001a\u00020\u000f2\u0017\u0010J\u001a\u0013\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0002\bIH\u0007¢\u0006\u0004\bv\u0010L\u001a\u000f\u0010w\u001a\u00020\u0005H\u0003¢\u0006\u0004\bw\u0010x\"\u0014\u0010z\u001a\u00020y8\u0006X\u0086T¢\u0006\u0006\n\u0004\bz\u0010{\"\u0014\u0010|\u001a\u00020y8\u0006X\u0086T¢\u0006\u0006\n\u0004\b|\u0010{¨\u0006\u0080\u0001²\u0006\f\u0010}\u001a\u00020\u001a8\nX\u008a\u0084\u0002²\u0006\f\u0010\u007f\u001a\u00020~8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInViewModel;", "checkInViewModel", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArguments;", "checkInArguments", "Lkotlin/Function0;", "", "onCreditCardClick", "onPinsCardClick", "onPetPolicyCardClick", "onRoomRequestCardClick", "onResortMessagingClick", "onAddressCardClick", "onArrivalTimeClick", "onTermsAndConditionsClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "onNavigateToUrl", "onBack", "onExitCheckIn", "onSuccessCheckIn", "CheckInScreen", "(Lcom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInViewModel;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArguments;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;III)V", "Landroidx/compose/foundation/layout/v;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainState;", "checkInMainState", "loaderText", "onCompleteCheckIn", "onReloadCheckIn", "CheckInContent", "(Landroidx/compose/foundation/layout/v;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainState;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;III)V", "Landroidx/compose/ui/e;", "modifier", "", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo;", "checkInInfoList", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCardsCopies;", "cardsCopies", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCopies;", "checkInCommonCopies", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainError;", "errorCheckInCommit", "messagingPreselections", "CheckInList", "(Landroidx/compose/ui/e;Ljava/util/List;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCardsCopies;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCopies;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainError;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;III)V", "", "isCompleted", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CardStatusCopies;", "cardStatusCopies", "StatusHeader", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CardStatusCopies;Ln1/m;I)V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CardButtonsCopies;", "buttonsCopies", "actionButtonTitle", "onClick", "CheckInCardButton", "(Ljava/lang/Boolean;Landroidx/compose/ui/e;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CardButtonsCopies;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "CheckInCardButtonOptional", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CardButtonsCopies;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInAddressInfo;", "checkInUserInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressCard;", "addressCardCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;", "commonCopies", "checkIncompleteError", "CheckInAddress", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInAddressInfo;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressCard;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainError;Ln1/m;I)V", "title", "address", "Landroidx/compose/foundation/layout/f3;", "Lkotlin/ExtensionFunctionType;", "button", "UserCardContent", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInCreditCard;", "checkInCreditCardInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CreditCardContainer;", "creditCardContainerCopies", "commonsCopies", "CheckInCreditCard", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInCreditCard;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CreditCardContainer;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainError;Ln1/m;I)V", "Landroidx/compose/foundation/layout/f0;", "errorMessage", "subtitle", "CreditCardContent", "(Ljava/lang/String;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInPinInfo;", "checkInPinInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsCopiesCard;", "checkInPinCardCopies", "CheckInPinInfo", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInPinInfo;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsCopiesCard;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainError;Ln1/m;I)V", "PinCardContent", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInMessaging;", "checkInMessagingInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingCard;", "checkInMessagingCardCopies", "CheckInMessagingInfo", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInMessaging;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingCard;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainError;Ln1/m;I)V", "MessagingCardContent", "sectionTitle", "facilityName", "reservationDate", "travelParty", "CheckInReservationInfo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainError;Ln1/m;I)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInOptionals;", "checkInOptionals", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestCardCopies;", "roomRequestCardCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyCardCopies;", "petPolicyCardCopies", "CheckInOptional", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInOptionals;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestCardCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyCardCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "RoomRequestsCardContent", "PetsCardContent", "CheckInListPreview", "(Ln1/m;I)V", "", "DEFAULT_PADDING_VALUE", "I", "START_POSITION", "checkInState", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardState;", "dPayState", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 11 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 12 Composer.kt\nandroidx/compose/runtime/Updater\n+ 13 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 16 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 17 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,1067:1\n75#2:1068\n75#2:1080\n75#2:1081\n75#2:1102\n68#3:1069\n57#3,10:1070\n68#3:1103\n60#3,7:1104\n607#4:1082\n604#4,6:1083\n607#4:1148\n604#4,6:1149\n1282#5,3:1089\n1285#5,3:1093\n1282#5,6:1096\n1282#5,6:1111\n1282#5,6:1117\n1282#5,6:1123\n1282#5,6:1129\n1282#5,6:1135\n1282#5,6:1142\n1282#5,3:1155\n1285#5,3:1159\n1282#5,6:1162\n1282#5,6:1169\n1282#5,6:1279\n1282#5,6:1322\n1282#5,6:1328\n1282#5,6:1334\n1282#5,6:1340\n1282#5,6:1357\n605#6:1092\n605#6:1158\n113#7:1141\n113#7:1168\n113#7:1176\n113#7:1177\n113#7:1178\n113#7:1179\n113#7:1180\n113#7:1218\n113#7:1219\n113#7:1258\n113#7:1259\n113#7:1260\n113#7:1265\n113#7:1266\n113#7:1271\n113#7:1363\n113#7:1364\n113#7:1365\n113#7:1366\n113#7:1367\n113#7:1368\n113#7:1369\n113#7:1411\n113#7:1412\n113#7:1413\n113#7:1455\n113#7:1456\n113#7:1457\n113#7:1537\n1#8:1175\n87#9:1181\n84#9,9:1182\n94#9:1270\n87#9:1499\n83#9,10:1500\n94#9:1541\n80#10,6:1191\n87#10,3:1206\n90#10,2:1215\n80#10,6:1231\n87#10,3:1246\n90#10,2:1255\n94#10:1263\n94#10:1269\n80#10,6:1295\n87#10,3:1310\n90#10,2:1319\n94#10:1348\n80#10,6:1380\n87#10,3:1395\n90#10,2:1404\n94#10:1409\n80#10,6:1424\n87#10,3:1439\n90#10,2:1448\n94#10:1453\n80#10,6:1468\n87#10,3:1483\n90#10,2:1492\n94#10:1497\n80#10,6:1510\n87#10,3:1525\n90#10,2:1534\n94#10:1540\n391#11,9:1197\n400#11:1217\n391#11,9:1237\n400#11:1257\n401#11,2:1261\n401#11,2:1267\n391#11,9:1301\n400#11:1321\n401#11,2:1346\n391#11,9:1386\n400#11,3:1406\n391#11,9:1430\n400#11,3:1450\n391#11,9:1474\n400#11,3:1494\n391#11,9:1516\n400#11:1536\n401#11,2:1538\n4360#12,6:1209\n4360#12,6:1249\n4360#12,6:1313\n4360#12,6:1398\n4360#12,6:1442\n4360#12,6:1486\n4360#12,6:1528\n99#13:1220\n95#13,10:1221\n106#13:1264\n99#13:1370\n96#13,9:1371\n106#13:1410\n99#13:1414\n96#13,9:1415\n106#13:1454\n99#13:1458\n96#13,9:1459\n106#13:1498\n85#14:1272\n85#14:1273\n66#15,5:1274\n70#16:1285\n67#16,9:1286\n77#16:1349\n174#17,7:1350\n*S KotlinDebug\n*F\n+ 1 CheckInScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInScreenKt\n*L\n107#1:1068\n122#1:1080\n123#1:1081\n129#1:1102\n107#1:1069\n107#1:1070,10\n127#1:1103\n127#1:1104,7\n124#1:1082\n124#1:1083,6\n344#1:1148\n344#1:1149,6\n124#1:1089,3\n124#1:1093,3\n125#1:1096,6\n135#1:1111,6\n139#1:1117,6\n158#1:1123,6\n171#1:1129,6\n177#1:1135,6\n312#1:1142,6\n344#1:1155,3\n344#1:1159,3\n346#1:1162,6\n357#1:1169,6\n185#1:1279,6\n231#1:1322,6\n223#1:1328,6\n233#1:1334,6\n239#1:1340,6\n437#1:1357,6\n124#1:1092\n344#1:1158\n205#1:1141\n355#1:1168\n519#1:1176\n577#1:1177\n634#1:1178\n700#1:1179\n766#1:1180\n772#1:1218\n778#1:1219\n788#1:1258\n789#1:1259\n790#1:1260\n802#1:1265\n806#1:1266\n824#1:1271\n439#1:1363\n447#1:1364\n454#1:1365\n455#1:1366\n539#1:1367\n540#1:1368\n541#1:1369\n666#1:1411\n667#1:1412\n668#1:1413\n731#1:1455\n732#1:1456\n733#1:1457\n850#1:1537\n763#1:1181\n763#1:1182,9\n763#1:1270\n831#1:1499\n831#1:1500,10\n831#1:1541\n763#1:1191,6\n763#1:1206,3\n763#1:1215,2\n780#1:1231,6\n780#1:1246,3\n780#1:1255,2\n780#1:1263\n763#1:1269\n208#1:1295,6\n208#1:1310,3\n208#1:1319,2\n208#1:1348\n538#1:1380,6\n538#1:1395,3\n538#1:1404,2\n538#1:1409\n665#1:1424,6\n665#1:1439,3\n665#1:1448,2\n665#1:1453\n730#1:1468,6\n730#1:1483,3\n730#1:1492,2\n730#1:1497\n831#1:1510,6\n831#1:1525,3\n831#1:1534,2\n831#1:1540\n763#1:1197,9\n763#1:1217\n780#1:1237,9\n780#1:1257\n780#1:1261,2\n763#1:1267,2\n208#1:1301,9\n208#1:1321\n208#1:1346,2\n538#1:1386,9\n538#1:1406,3\n665#1:1430,9\n665#1:1450,3\n730#1:1474,9\n730#1:1494,3\n831#1:1516,9\n831#1:1536\n831#1:1538,2\n763#1:1209,6\n780#1:1249,6\n208#1:1313,6\n538#1:1398,6\n665#1:1442,6\n730#1:1486,6\n831#1:1528,6\n780#1:1220\n780#1:1221,10\n780#1:1264\n538#1:1370\n538#1:1371,9\n538#1:1410\n665#1:1414\n665#1:1415,9\n665#1:1454\n730#1:1458\n730#1:1459,9\n730#1:1498\n131#1:1272\n132#1:1273\n155#1:1274,5\n208#1:1285\n208#1:1286,9\n208#1:1349\n358#1:1350,7\n*E\n"})
public final class CheckInScreenKt {
    public static final int DEFAULT_PADDING_VALUE = 16;
    public static final int START_POSITION = 0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[androidx.lifecycle.u.a.values().length];
            try {
                iArr[androidx.lifecycle.u.a.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.lifecycle.u.a.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CheckInAddress(final CheckInInfo.CheckInAddressInfo checkInAddressInfo, final AddressCard addressCard, final CheckInStaticCopiesCommons checkInStaticCopiesCommons, final Function0<Unit> function0, final CheckInMainError checkInMainError, n1.m mVar, final int i) {
        int i2;
        AddressCard addressCard2;
        final Function0<Unit> function1;
        CheckInMainError checkInMainError2;
        n1.m mVarA = mVar.A(1178996086);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(checkInAddressInfo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            addressCard2 = addressCard;
            i2 |= mVarA.changed(addressCard2) ? 32 : 16;
        } else {
            addressCard2 = addressCard;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(checkInStaticCopiesCommons) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function1 = function0;
            i2 |= mVarA.P(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        if ((i & 24576) == 0) {
            checkInMainError2 = checkInMainError;
            i2 |= mVarA.changed(checkInMainError2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        } else {
            checkInMainError2 = checkInMainError;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1178996086, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInAddress (CheckInScreen.kt:516)");
            }
            final AddressCard addressCard3 = addressCard2;
            final CheckInMainError checkInMainError3 = checkInMainError2;
            CheckInCardKt.CheckInCard(v1.v.e(-2127932188, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.x6
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInAddress$lambda$0(checkInAddressInfo, checkInStaticCopiesCommons, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), v1.v.e(-220861515, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.y6
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInScreenKt.CheckInAddress$lambda$1(addressCard3, checkInAddressInfo, checkInMainError3, checkInStaticCopiesCommons, function1, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), androidx.compose.foundation.layout.p2.r(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(20), 7, (Object) null), mVarA, 438, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z6
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInAddress$lambda$2(checkInAddressInfo, addressCard, checkInStaticCopiesCommons, function0, checkInMainError, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInAddress$lambda$0(CheckInInfo.CheckInAddressInfo checkInAddressInfo, CheckInStaticCopiesCommons checkInStaticCopiesCommons, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2127932188, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInAddress.<anonymous> (CheckInScreen.kt:520)");
            }
            StatusHeader(checkInAddressInfo.isCompleted(), checkInStaticCopiesCommons != null ? checkInStaticCopiesCommons.getCardStatus() : null, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x011f  */
    public static final Unit CheckInAddress$lambda$1(AddressCard addressCard, final CheckInInfo.CheckInAddressInfo checkInAddressInfo, CheckInMainError checkInMainError, final CheckInStaticCopiesCommons checkInStaticCopiesCommons, final Function0 function0, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$CheckInCard");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-220861515, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInAddress.<anonymous> (CheckInScreen.kt:526)");
            }
            String title = addressCard != null ? addressCard.getTitle() : null;
            if (title == null) {
                title = "";
            }
            String strAddressToDisplay = InfoDisplayUtilsKt.addressToDisplay(checkInAddressInfo, addressCard);
            UserCardContent(title, strAddressToDisplay != null ? strAddressToDisplay : "", v1.v.e(-921424418, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.o6
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInScreenKt.CheckInAddress$lambda$1$0(checkInAddressInfo, checkInStaticCopiesCommons, function0, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 384);
            if ((checkInMainError != null ? checkInMainError.getType() : null) instanceof CheckInMainErrorType.IncompleteCheckInInfoError) {
                Boolean boolIsCompleted = checkInAddressInfo.isCompleted();
                Intrinsics.checkNotNull(boolIsCompleted);
                if (boolIsCompleted.booleanValue()) {
                    mVar.s(182443021);
                } else {
                    mVar.s(205076369);
                    float f = 16;
                    androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(androidx.compose.ui.e.a, x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f), x3.h.h(f), 2, (Object) null);
                    x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVar, 0);
                    int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
                    n1.i0 i0VarF = mVar.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarR);
                    z2.g.a aVar = z2.g.k0;
                    Function0 function0A = aVar.a();
                    if (mVar.B() == null) {
                        n1.h.d();
                    }
                    mVar.k();
                    if (mVar.z()) {
                        mVar.T(function0A);
                    } else {
                        mVar.g();
                    }
                    n1.m mVarA = n1.z4.a(mVar);
                    n1.z4.b(mVarA, d0VarB, aVar.e());
                    n1.z4.b(mVarA, i0VarF, aVar.g());
                    Function2 function2B = aVar.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    n1.z4.b(mVarA, eVarE, aVar.f());
                    androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                    CheckInTextFieldKt.SupportingError(addressCard != null ? addressCard.getRequiredError() : null, mVar, 0, 0);
                    mVar.i();
                }
            } else {
                mVar.s(182443021);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInAddress$lambda$1$0(CheckInInfo.CheckInAddressInfo checkInAddressInfo, CheckInStaticCopiesCommons checkInStaticCopiesCommons, Function0 function0, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$UserCardContent");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-921424418, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInAddress.<anonymous>.<anonymous> (CheckInScreen.kt:530)");
            }
            CheckInCardButton(checkInAddressInfo.isCompleted(), null, checkInStaticCopiesCommons != null ? checkInStaticCopiesCommons.getCardButtons() : null, null, function0, mVar, 0, 10);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInAddress$lambda$2(CheckInInfo.CheckInAddressInfo checkInAddressInfo, AddressCard addressCard, CheckInStaticCopiesCommons checkInStaticCopiesCommons, Function0 function0, CheckInMainError checkInMainError, int i, n1.m mVar, int i2) {
        CheckInAddress(checkInAddressInfo, addressCard, checkInStaticCopiesCommons, function0, checkInMainError, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInCardButton(@Nullable final Boolean bool, @Nullable androidx.compose.ui.e eVar, @Nullable CardButtonsCopies cardButtonsCopies, @Nullable String str, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final androidx.compose.ui.e eVar2;
        final String str2;
        final CardButtonsCopies cardButtonsCopies2;
        androidx.compose.ui.e eVar3;
        String addText;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(-225725949);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(bool) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(eVar) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= mVarA.changed(cardButtonsCopies) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= mVarA.changed(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.a;
            }
            CardButtonsCopies cardButtonsCopies3 = i5 != 0 ? null : cardButtonsCopies;
            String str3 = "";
            String str4 = i6 != 0 ? "" : str;
            if (n1.w.P()) {
                n1.w.Y(-225725949, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInCardButton (CheckInScreen.kt:480)");
            }
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                mVarA.s(1317284802);
                addText = cardButtonsCopies3 != null ? cardButtonsCopies3.getEditText() : null;
                eVar3 = eVar;
                CheckInCardKt.EditButton(eVar3, addText != null ? addText : "", function0, mVarA, ((i3 >> 3) & 14) | ((i3 >> 6) & 896), 0);
                mVarA.q();
            } else {
                androidx.compose.ui.e eVar4 = eVar;
                mVarA.s(1317391814);
                if (str4.length() == 0) {
                    addText = cardButtonsCopies3 != null ? cardButtonsCopies3.getAddText() : null;
                    if (addText != null) {
                        str3 = addText;
                    }
                } else {
                    str3 = str4;
                }
                CheckInCardKt.ActionButton(str3, function0, eVar4, mVarA, ((i3 >> 9) & 112) | ((i3 << 3) & 896), 0);
                eVar3 = eVar4;
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar3;
            cardButtonsCopies2 = cardButtonsCopies3;
            str2 = str4;
        } else {
            mVarA.n();
            eVar2 = eVar;
            str2 = str;
            cardButtonsCopies2 = cardButtonsCopies;
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.d7
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInCardButton$lambda$1(bool, eVar2, cardButtonsCopies2, str2, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInCardButton$lambda$1(Boolean bool, androidx.compose.ui.e eVar, CardButtonsCopies cardButtonsCopies, String str, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        CheckInCardButton(bool, eVar, cardButtonsCopies, str, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void CheckInCardButtonOptional(@Nullable final Boolean bool, @Nullable CardButtonsCopies cardButtonsCopies, @Nullable String str, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        String str2;
        String addText;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(-1469587134);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(bool) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(cardButtonsCopies) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= mVarA.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            if (i4 != 0) {
                cardButtonsCopies = null;
            }
            if (i5 != 0) {
                str = "";
            }
            if (n1.w.P()) {
                n1.w.Y(-1469587134, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInCardButtonOptional (CheckInScreen.kt:498)");
            }
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                mVarA.s(-1868451800);
                addText = cardButtonsCopies != null ? cardButtonsCopies.getEditText() : null;
                CheckInCardKt.EditButton(null, addText == null ? "" : addText, function0, mVarA, (i3 >> 3) & 896, 1);
                mVarA.q();
            } else {
                mVarA.s(-1868356599);
                if (str.length() == 0) {
                    addText = cardButtonsCopies != null ? cardButtonsCopies.getAddText() : null;
                    str2 = addText != null ? addText : "";
                } else {
                    str2 = str;
                }
                CheckInCardKt.EditButton(null, str2, function0, mVarA, (i3 >> 3) & 896, 1);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        final CardButtonsCopies cardButtonsCopies2 = cardButtonsCopies;
        final String str3 = str;
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInCardButtonOptional$lambda$1(bool, cardButtonsCopies2, str3, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInCardButtonOptional$lambda$1(Boolean bool, CardButtonsCopies cardButtonsCopies, String str, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        CheckInCardButtonOptional(bool, cardButtonsCopies, str, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0172  */
    /* JADX WARN: Code duplicated, block: B:104:0x017a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0182  */
    /* JADX WARN: Code duplicated, block: B:108:0x0187  */
    /* JADX WARN: Code duplicated, block: B:115:0x019e  */
    /* JADX WARN: Code duplicated, block: B:118:0x01a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:135:0x026c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0280  */
    /* JADX WARN: Code duplicated, block: B:139:0x0283  */
    /* JADX WARN: Code duplicated, block: B:143:0x028b  */
    /* JADX WARN: Code duplicated, block: B:150:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:153:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:155:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:158:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:54:0x0102  */
    /* JADX WARN: Code duplicated, block: B:58:0x010a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0110  */
    /* JADX WARN: Code duplicated, block: B:61:0x0113  */
    /* JADX WARN: Code duplicated, block: B:65:0x011b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0121  */
    /* JADX WARN: Code duplicated, block: B:68:0x0124  */
    /* JADX WARN: Code duplicated, block: B:72:0x012c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x0135  */
    /* JADX WARN: Code duplicated, block: B:79:0x013d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0143  */
    /* JADX WARN: Code duplicated, block: B:83:0x0148  */
    /* JADX WARN: Code duplicated, block: B:86:0x014e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0154  */
    /* JADX WARN: Code duplicated, block: B:92:0x015e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0164  */
    /* JADX WARN: Code duplicated, block: B:98:0x016c  */
    public static final void CheckInContent(@NotNull final androidx.compose.foundation.layout.v vVar, @NotNull final CheckInMainState checkInMainState, @Nullable String str, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @NotNull final Function0<Unit> function2, @NotNull final Function0<Unit> function3, @NotNull final Function0<Unit> function4, @NotNull final Function0<Unit> function5, @NotNull final Function0<Unit> function6, @NotNull Function1<? super String, Unit> function7, @NotNull final Function0<Unit> function8, @NotNull final Function0<Unit> function9, @NotNull final Function0<Unit> function10, @NotNull final Function0<Unit> function11, @Nullable n1.m mVar, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        boolean z;
        final Function1<? super String, Unit> function12;
        n1.m mVar2;
        final String str2;
        n1.w3 w3VarC;
        String str3;
        String str4;
        n1.m mVar3;
        char c;
        boolean z2;
        boolean z3;
        Object objN;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(vVar, "<this>");
        Intrinsics.checkNotNullParameter(checkInMainState, "checkInMainState");
        Intrinsics.checkNotNullParameter(function0, "onAddressCardClick");
        Intrinsics.checkNotNullParameter(function1, "onCreditCardClick");
        Intrinsics.checkNotNullParameter(function2, "onPinsCardClick");
        Intrinsics.checkNotNullParameter(function3, "onPetPolicyCardClick");
        Intrinsics.checkNotNullParameter(function4, "onRoomRequestCardClick");
        Intrinsics.checkNotNullParameter(function5, "onResortMessagingClick");
        Intrinsics.checkNotNullParameter(function6, "onArrivalTimeClick");
        Intrinsics.checkNotNullParameter(function7, "onNavigateToUrl");
        Intrinsics.checkNotNullParameter(function8, "onTermsAndConditionsClick");
        Intrinsics.checkNotNullParameter(function9, "onCompleteCheckIn");
        Intrinsics.checkNotNullParameter(function10, "onSuccessCheckIn");
        Intrinsics.checkNotNullParameter(function11, "onReloadCheckIn");
        n1.m mVarA = mVar.A(24321588);
        if ((i & 6) == 0) {
            i4 = i | (mVarA.changed(vVar) ? 4 : 2);
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= mVarA.P(checkInMainState) ? 32 : 16;
        }
        int i14 = i4;
        int i15 = i3 & 2;
        if (i15 == 0) {
            if ((i & 384) == 0) {
                i14 |= mVarA.changed(str) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (mVarA.P(function0)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i14 |= i13;
            }
            if ((i & 24576) == 0) {
                if (mVarA.P(function1)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i14 |= i12;
            }
            if ((196608 & i) == 0) {
                if (mVarA.P(function2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i14 |= i11;
            }
            if ((1572864 & i) == 0) {
                if (mVarA.P(function3)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i14 |= i10;
            }
            if ((12582912 & i) == 0) {
                if (mVarA.P(function4)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i14 |= i9;
            }
            if ((100663296 & i) == 0) {
                if (mVarA.P(function5)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i14 |= i8;
            }
            if ((805306368 & i) == 0) {
                if (mVarA.P(function6)) {
                    i7 = 536870912;
                } else {
                    i7 = 268435456;
                }
                i14 |= i7;
            }
            i5 = i14;
            if ((i2 & 6) == 0) {
                i6 = i2 | (mVarA.P(function7) ? 4 : 2);
            } else {
                i6 = i2;
            }
            if ((i2 & 48) == 0) {
                i6 |= mVarA.P(function8) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i6 |= mVarA.P(function9) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i6 |= mVarA.P(function10) ? 2048 : 1024;
            }
            if ((i2 & 24576) != 0) {
                i6 |= mVarA.P(function11) ? 16384 : 8192;
            }
            if ((i5 & 306783379) == 306783378 || (i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i5 & 1)) {
                if (i15 != 0) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                if (n1.w.P()) {
                    n1.w.Y(24321588, i5, i6, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInContent (CheckInScreen.kt:279)");
                }
                if (checkInMainState.isLoading()) {
                    mVarA.s(-1284416947);
                    CheckInLottieLoaderKt.LottieLoader(vVar.h(androidx.compose.ui.e.a, b2.e.a.e()), str3, mVarA, (i5 >> 3) & 112, 0);
                } else {
                    mVarA.s(-1297186002);
                }
                mVarA.q();
                if (!checkInMainState.getCheckInContent().isEmpty() || checkInMainState.isLoading()) {
                    str4 = str3;
                    mVar3 = mVarA;
                    c = 4;
                    mVar3.s(-1297186002);
                } else {
                    mVarA.s(-1284129887);
                    int i16 = i5 << 9;
                    int i17 = i5 >> 18;
                    int i18 = ((i5 >> 9) & 14) | (i17 & 112) | (i17 & 896) | (i17 & 7168) | ((i6 << 9) & 57344);
                    str4 = str3;
                    c = 4;
                    CheckInList(null, checkInMainState.getCheckInContent(), checkInMainState.getCheckInHomeScreenCardsCopies(), checkInMainState.getCheckInHomeScreenCopies(), checkInMainState.getCheckInError(), checkInMainState.getMessagingCardSelections(), function9, function1, function2, function3, function0, function4, function5, function6, function8, mVarA, ((i6 << 12) & 3670016) | (i16 & 29360128) | (i16 & 234881024) | (i16 & 1879048192), i18, 1);
                    mVar3 = mVarA;
                }
                mVar3.q();
                if ((i6 & 14) == c) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((i6 & 7168) == 2048);
                objN = mVar3.N();
                if (!z3 || objN == n1.m.a.a()) {
                    function12 = function7;
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i6
                        public final Object invoke(Object obj) {
                            return CheckInScreenKt.CheckInContent$lambda$0$0(function12, function10, (String) obj);
                        }
                    };
                    mVar3.G(objN);
                } else {
                    function12 = function7;
                }
                CheckInScreenManagerKt.CheckInScreenManager(null, checkInMainState, function10, (Function1) objN, function11, mVar3, (i5 & 112) | ((i6 >> 3) & 896) | (i6 & 57344), 1);
                mVar2 = mVar3;
                if (n1.w.P()) {
                    n1.w.X();
                }
                str2 = str4;
            } else {
                function12 = function7;
                mVar2 = mVarA;
                mVar2.n();
                str2 = str;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j6
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInScreenKt.CheckInContent$lambda$1(vVar, checkInMainState, str2, function0, function1, function2, function3, function4, function5, function6, function12, function8, function9, function10, function11, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 384;
        if ((i & 3072) == 0) {
            if (mVarA.P(function0)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i14 |= i13;
        }
        if ((i & 24576) == 0) {
            if (mVarA.P(function1)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i14 |= i12;
        }
        if ((196608 & i) == 0) {
            if (mVarA.P(function2)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i14 |= i11;
        }
        if ((1572864 & i) == 0) {
            if (mVarA.P(function3)) {
                i10 = 1048576;
            } else {
                i10 = 524288;
            }
            i14 |= i10;
        }
        if ((12582912 & i) == 0) {
            if (mVarA.P(function4)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i14 |= i9;
        }
        if ((100663296 & i) == 0) {
            if (mVarA.P(function5)) {
                i8 = 67108864;
            } else {
                i8 = 33554432;
            }
            i14 |= i8;
        }
        if ((805306368 & i) == 0) {
            if (mVarA.P(function6)) {
                i7 = 536870912;
            } else {
                i7 = 268435456;
            }
            i14 |= i7;
        }
        i5 = i14;
        if ((i2 & 6) == 0) {
            i6 = i2 | (mVarA.P(function7) ? 4 : 2);
        } else {
            i6 = i2;
        }
        if ((i2 & 48) == 0) {
            i6 |= mVarA.P(function8) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i6 |= mVarA.P(function9) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i6 |= mVarA.P(function10) ? 2048 : 1024;
        }
        if ((i2 & 24576) != 0) {
            i6 |= mVarA.P(function11) ? 16384 : 8192;
        }
        if ((i5 & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (mVarA.e(z, i5 & 1)) {
            if (i15 != 0) {
                str3 = "";
            } else {
                str3 = str;
            }
            if (n1.w.P()) {
                n1.w.Y(24321588, i5, i6, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInContent (CheckInScreen.kt:279)");
            }
            if (checkInMainState.isLoading()) {
                mVarA.s(-1284416947);
                CheckInLottieLoaderKt.LottieLoader(vVar.h(androidx.compose.ui.e.a, b2.e.a.e()), str3, mVarA, (i5 >> 3) & 112, 0);
            } else {
                mVarA.s(-1297186002);
            }
            mVarA.q();
            if (checkInMainState.getCheckInContent().isEmpty()) {
                str4 = str3;
                mVar3 = mVarA;
                c = 4;
                mVar3.s(-1297186002);
            } else {
                str4 = str3;
                mVar3 = mVarA;
                c = 4;
                mVar3.s(-1297186002);
            }
            mVar3.q();
            if ((i6 & 14) == c) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | ((i6 & 7168) == 2048);
            objN = mVar3.N();
            if (z3) {
                function12 = function7;
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i6
                    public final Object invoke(Object obj) {
                        return CheckInScreenKt.CheckInContent$lambda$0$0(function12, function10, (String) obj);
                    }
                };
                mVar3.G(objN);
            } else {
                function12 = function7;
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i6
                    public final Object invoke(Object obj) {
                        return CheckInScreenKt.CheckInContent$lambda$0$0(function12, function10, (String) obj);
                    }
                };
                mVar3.G(objN);
            }
            CheckInScreenManagerKt.CheckInScreenManager(null, checkInMainState, function10, (Function1) objN, function11, mVar3, (i5 & 112) | ((i6 >> 3) & 896) | (i6 & 57344), 1);
            mVar2 = mVar3;
            if (n1.w.P()) {
                n1.w.X();
            }
            str2 = str4;
        } else {
            function12 = function7;
            mVar2 = mVarA;
            mVar2.n();
            str2 = str;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j6
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInContent$lambda$1(vVar, checkInMainState, str2, function0, function1, function2, function3, function4, function5, function6, function12, function8, function9, function10, function11, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInContent$lambda$0$0(Function1 function1, Function0 function0, String str) {
        Intrinsics.checkNotNullParameter(str, "urlToNavigate");
        if (!StringsKt.isBlank(str)) {
            function1.invoke(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInContent$lambda$1(androidx.compose.foundation.layout.v vVar, CheckInMainState checkInMainState, String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function1 function7, Function0 function8, Function0 function9, Function0 function10, Function0 function11, int i, int i2, int i3, n1.m mVar, int i4) {
        CheckInContent(vVar, checkInMainState, str, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, mVar, n1.b3.a(i | 1), n1.b3.a(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    public static final void CheckInCreditCard(final CheckInInfo.CheckInCreditCard checkInCreditCard, final CreditCardContainer creditCardContainer, final CheckInStaticCopiesCommons checkInStaticCopiesCommons, final Function0<Unit> function0, final CheckInMainError checkInMainError, n1.m mVar, final int i) {
        int i2;
        final Function0<Unit> function1;
        CheckInMainError checkInMainError2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(877781844);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(checkInCreditCard) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(creditCardContainer) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(checkInStaticCopiesCommons) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function1 = function0;
            i2 |= mVarA.P(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        if ((i & 24576) == 0) {
            checkInMainError2 = checkInMainError;
            i2 |= mVarA.changed(checkInMainError2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        } else {
            checkInMainError2 = checkInMainError;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(877781844, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInCreditCard (CheckInScreen.kt:569)");
            }
            String creditCardNumber = checkInCreditCard.getCreditCardNumber();
            String str = "";
            if (creditCardNumber != null) {
                if (StringsKt.contains$default(creditCardNumber, CommonNewRelicUtils.NULL_STRING, false, 2, (Object) null)) {
                    String noCardOnFile = creditCardContainer != null ? creditCardContainer.getNoCardOnFile() : null;
                    if (noCardOnFile != null) {
                        str = noCardOnFile;
                    }
                } else {
                    String creditCardType = checkInCreditCard.getCreditCardType();
                    str = creditCardType != null ? creditCardType : "";
                    str = str + " " + checkInCreditCard.getCreditCardNumber();
                }
            } else {
                String creditCardType2 = checkInCreditCard.getCreditCardType();
                if (creditCardType2 != null) {
                }
                str = str + " " + checkInCreditCard.getCreditCardNumber();
            }
            final String str2 = str;
            final CheckInMainError checkInMainError3 = checkInMainError2;
            mVar2 = mVarA;
            CheckInCardKt.CheckInCard(v1.v.e(-1978779326, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.a7
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInCreditCard$lambda$0(checkInCreditCard, checkInStaticCopiesCommons, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), v1.v.e(-1318306093, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.b7
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInScreenKt.CheckInCreditCard$lambda$1(creditCardContainer, str2, checkInMainError3, checkInCreditCard, checkInStaticCopiesCommons, function1, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), androidx.compose.foundation.layout.p2.r(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(20), 7, (Object) null), mVar2, 438, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.c7
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInCreditCard$lambda$2(checkInCreditCard, creditCardContainer, checkInStaticCopiesCommons, function0, checkInMainError, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInCreditCard$lambda$0(CheckInInfo.CheckInCreditCard checkInCreditCard, CheckInStaticCopiesCommons checkInStaticCopiesCommons, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1978779326, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInCreditCard.<anonymous> (CheckInScreen.kt:578)");
            }
            StatusHeader(checkInCreditCard.isCompleted(), checkInStaticCopiesCommons != null ? checkInStaticCopiesCommons.getCardStatus() : null, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInCreditCard$lambda$1(final CreditCardContainer creditCardContainer, String str, final CheckInMainError checkInMainError, final CheckInInfo.CheckInCreditCard checkInCreditCard, final CheckInStaticCopiesCommons checkInStaticCopiesCommons, final Function0 function0, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$CheckInCard");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1318306093, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInCreditCard.<anonymous> (CheckInScreen.kt:584)");
            }
            String title = creditCardContainer != null ? creditCardContainer.getTitle() : null;
            if (title == null) {
                title = "";
            }
            CreditCardContent(title, v1.v.e(-1003501945, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.n7
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInScreenKt.CheckInCreditCard$lambda$1$0(checkInMainError, checkInCreditCard, creditCardContainer, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), str, v1.v.e(-47172819, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.o7
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInScreenKt.CheckInCreditCard$lambda$1$1(checkInCreditCard, checkInStaticCopiesCommons, function0, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 3120);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    public static final Unit CheckInCreditCard$lambda$1$0(CheckInMainError checkInMainError, CheckInInfo.CheckInCreditCard checkInCreditCard, CreditCardContainer creditCardContainer, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        CheckInMainErrorType type;
        Boolean boolIsCompleted;
        Intrinsics.checkNotNullParameter(f0Var, "$this$CreditCardContent");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1003501945, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInCreditCard.<anonymous>.<anonymous> (CheckInScreen.kt:587)");
            }
            if ((checkInMainError != null ? checkInMainError.getType() : null) instanceof CheckInMainErrorType.DpayError) {
                Boolean boolIsCompleted2 = checkInCreditCard.isCompleted();
                Intrinsics.checkNotNull(boolIsCompleted2);
                if (boolIsCompleted2.booleanValue()) {
                    if (checkInMainError != null) {
                        type = checkInMainError.getType();
                    } else {
                        type = null;
                    }
                    if (type instanceof CheckInMainErrorType.IncompleteCheckInInfoError) {
                        boolIsCompleted = checkInCreditCard.isCompleted();
                        Intrinsics.checkNotNull(boolIsCompleted);
                        if (boolIsCompleted.booleanValue()) {
                            mVar.s(1941382727);
                            mVar.q();
                        } else {
                            mVar.s(1941274258);
                            CheckInTextFieldKt.SupportingError(creditCardContainer != null ? creditCardContainer.getRequiredError() : null, mVar, 0, 0);
                            mVar.q();
                        }
                    } else {
                        mVar.s(1941382727);
                        mVar.q();
                    }
                } else {
                    mVar.s(1941033481);
                    CheckInTextFieldKt.SupportingError(creditCardContainer != null ? creditCardContainer.getInvalidCreditCardError() : null, mVar, 0, 0);
                    mVar.q();
                }
            } else {
                if (checkInMainError != null) {
                    type = checkInMainError.getType();
                } else {
                    type = null;
                }
                if (type instanceof CheckInMainErrorType.IncompleteCheckInInfoError) {
                    boolIsCompleted = checkInCreditCard.isCompleted();
                    Intrinsics.checkNotNull(boolIsCompleted);
                    if (boolIsCompleted.booleanValue()) {
                        mVar.s(1941274258);
                        CheckInTextFieldKt.SupportingError(creditCardContainer != null ? creditCardContainer.getRequiredError() : null, mVar, 0, 0);
                        mVar.q();
                    } else {
                        mVar.s(1941382727);
                        mVar.q();
                    }
                } else {
                    mVar.s(1941382727);
                    mVar.q();
                }
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInCreditCard$lambda$1$1(CheckInInfo.CheckInCreditCard checkInCreditCard, CheckInStaticCopiesCommons checkInStaticCopiesCommons, Function0 function0, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(f3Var, "$this$CreditCardContent");
        if ((i & 6) == 0) {
            i2 = (mVar.changed(f3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-47172819, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInCreditCard.<anonymous>.<anonymous> (CheckInScreen.kt:597)");
            }
            CheckInCardButton(checkInCreditCard.isCompleted(), f3Var.b(androidx.compose.ui.e.a, b2.e.a.i()), checkInStaticCopiesCommons != null ? checkInStaticCopiesCommons.getCardButtons() : null, null, function0, mVar, 0, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInCreditCard$lambda$2(CheckInInfo.CheckInCreditCard checkInCreditCard, CreditCardContainer creditCardContainer, CheckInStaticCopiesCommons checkInStaticCopiesCommons, Function0 function0, CheckInMainError checkInMainError, int i, n1.m mVar, int i2) {
        CheckInCreditCard(checkInCreditCard, creditCardContainer, checkInStaticCopiesCommons, function0, checkInMainError, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInList(@Nullable androidx.compose.ui.e eVar, @NotNull final List<? extends CheckInInfo> list, @Nullable final CheckInMainScreenCardsCopies checkInMainScreenCardsCopies, @Nullable final CheckInMainScreenCopies checkInMainScreenCopies, @Nullable final CheckInMainError checkInMainError, @NotNull final String str, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @NotNull final Function0<Unit> function2, @NotNull final Function0<Unit> function3, @NotNull final Function0<Unit> function4, @NotNull final Function0<Unit> function5, @NotNull final Function0<Unit> function6, @NotNull final Function0<Unit> function7, @NotNull final Function0<Unit> function8, @Nullable n1.m mVar, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        n1.m mVar2;
        final androidx.compose.ui.e eVar2;
        n1.m mVar3;
        androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(list, "checkInInfoList");
        Intrinsics.checkNotNullParameter(str, "messagingPreselections");
        Intrinsics.checkNotNullParameter(function0, "onCompleteCheckIn");
        Intrinsics.checkNotNullParameter(function1, "onCreditCardClick");
        Intrinsics.checkNotNullParameter(function2, "onPinsCardClick");
        Intrinsics.checkNotNullParameter(function3, "onPetPolicyCardClick");
        Intrinsics.checkNotNullParameter(function4, "onAddressCardClick");
        Intrinsics.checkNotNullParameter(function5, "onRoomRequestCardClick");
        Intrinsics.checkNotNullParameter(function6, "onResortMessagingClick");
        Intrinsics.checkNotNullParameter(function7, "onArrivalTimeClick");
        Intrinsics.checkNotNullParameter(function8, "onTermsAndConditionsClick");
        n1.m mVarA = mVar.A(-1917716298);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = i | (mVarA.changed(eVar) ? 4 : 2);
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= mVarA.P(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= mVarA.changed(checkInMainScreenCardsCopies) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= mVarA.changed(checkInMainScreenCopies) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= mVarA.changed(checkInMainError) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((i & 196608) == 0) {
            i4 |= mVarA.changed(str) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= mVarA.P(function0) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= mVarA.P(function1) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= mVarA.P(function2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i4 |= mVarA.P(function3) ? 536870912 : 268435456;
        }
        int i7 = i4;
        if ((i2 & 6) == 0) {
            i5 = i2 | (mVarA.P(function4) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= mVarA.P(function5) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= mVarA.P(function6) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= mVarA.P(function7) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= mVarA.P(function8) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        int i8 = i5;
        if (mVarA.e(((i7 & 306783379) == 306783378 && (i8 & 9363) == 9362) ? false : true, i7 & 1)) {
            androidx.compose.ui.e eVar4 = i6 != 0 ? androidx.compose.ui.e.a : eVar;
            if (n1.w.P()) {
                n1.w.Y(-1917716298, i7, i8, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInList (CheckInScreen.kt:340)");
            }
            LazyListState lazyListStateC = androidx.compose.foundation.lazy.b.c(0, 0, mVarA, 0, 3);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN);
            }
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN;
            int i9 = 57344 & i7;
            boolean zP = (i9 == 16384) | mVarA.P(p0Var) | mVarA.changed(lazyListStateC);
            Object objN2 = mVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new CheckInScreenKt$CheckInList$1$1(checkInMainError, p0Var, lazyListStateC, null);
                mVarA.G(objN2);
            }
            n1.z0.g(checkInMainError, (Function2) objN2, mVarA, (i7 >> 12) & 14);
            androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(eVar4, x3.h.h(16), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
            boolean zP2 = ((i8 & 57344) == 16384) | mVarA.P(list) | ((i7 & 7168) == 2048) | (i9 == 16384) | ((i7 & 896) == 256) | ((i8 & 14) == 4) | ((29360128 & i7) == 8388608) | ((234881024 & i7) == 67108864) | ((i8 & 7168) == 2048) | ((458752 & i7) == 131072) | ((i8 & 896) == 256) | ((1879048192 & i7) == 536870912) | ((i8 & 112) == 32) | ((3670016 & i7) == 1048576);
            Object objN3 = mVarA.N();
            if (zP2 || objN3 == aVar.a()) {
                mVar3 = mVarA;
                eVar3 = eVar4;
                Function1 function9 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.x5
                    public final Object invoke(Object obj) {
                        return CheckInScreenKt.CheckInList$lambda$1$0(list, checkInMainScreenCopies, checkInMainError, checkInMainScreenCardsCopies, function4, function1, function2, function7, str, function6, function3, function5, function8, function0, (LazyListScope) obj);
                    }
                };
                mVar3.G(function9);
                objN3 = function9;
            } else {
                eVar3 = eVar4;
                mVar3 = mVarA;
            }
            mVar2 = mVar3;
            LazyDslKt.LazyColumn(eVarP, lazyListStateC, (androidx.compose.foundation.layout.s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (d0.w0) null, false, (OverscrollEffect) null, (Function1) objN3, mVar2, 0, 508);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar3;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar2 = eVar;
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.y5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInList$lambda$2(eVar2, list, checkInMainScreenCardsCopies, checkInMainScreenCopies, checkInMainError, str, function0, function1, function2, function3, function4, function5, function6, function7, function8, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInList$lambda$1$0(final List list, final CheckInMainScreenCopies checkInMainScreenCopies, final CheckInMainError checkInMainError, final CheckInMainScreenCardsCopies checkInMainScreenCardsCopies, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final String str, final Function0 function4, final Function0 function5, final Function0 function6, final Function0 function7, final Function0 function8, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        final Function1 function9 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.e6
            public final Object invoke(Object obj) {
                return CheckInScreenKt.CheckInList$lambda$1$0$0((CheckInInfo) obj);
            }
        };
        final Function1 function10 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.f6
            public final Object invoke(Object obj) {
                return CheckInScreenKt.CheckInList$lambda$1$0$1((CheckInInfo) obj);
            }
        };
        lazyListScope.items(list.size(), new Function1<Integer, Object>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenKt$CheckInList$lambda$1$0$$inlined$items$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return function9.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenKt$CheckInList$lambda$1$0$$inlined$items$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return function10.invoke(list.get(i));
            }
        }, v1.v.c(802480018, true, new Function4<i0.h, Integer, n1.m, Integer, Unit>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenKt$CheckInList$lambda$1$0$$inlined$items$3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
                invoke((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void invoke(i0.h hVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
                int i3;
                ReservationInfo checkInMainReservationTitle;
                if ((i2 & 6) == 0) {
                    i3 = (mVar.changed(hVar) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= mVar.w(i) ? 32 : 16;
                }
                if (!mVar.e((i3 & 147) != 146, i3 & 1)) {
                    mVar.n();
                    return;
                }
                if (n1.w.P()) {
                    n1.w.Y(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                CheckInInfo checkInInfo = (CheckInInfo) list.get(i);
                mVar.s(-1754198795);
                title = null;
                String title = null;
                if (checkInInfo instanceof CheckInInfo.CheckInReservationInfo) {
                    mVar.s(-56587672);
                    CheckInMainScreenCopies checkInMainScreenCopies2 = checkInMainScreenCopies;
                    if (checkInMainScreenCopies2 != null && (checkInMainReservationTitle = checkInMainScreenCopies2.getCheckInMainReservationTitle()) != null) {
                        title = checkInMainReservationTitle.getTitle();
                    }
                    if (title == null) {
                        title = "";
                    }
                    CheckInInfo.CheckInReservationInfo checkInReservationInfo = (CheckInInfo.CheckInReservationInfo) checkInInfo;
                    CheckInScreenKt.CheckInReservationInfo(title, checkInReservationInfo.getFacilityName(), checkInReservationInfo.getReservationDate(), checkInReservationInfo.getTravelParty(), checkInMainError, mVar, 0);
                    mVar.q();
                } else if (checkInInfo instanceof CheckInInfo.CheckInAddressInfo) {
                    mVar.s(-56573411);
                    CheckInInfo.CheckInAddressInfo checkInAddressInfo = (CheckInInfo.CheckInAddressInfo) checkInInfo;
                    CheckInMainScreenCardsCopies checkInMainScreenCardsCopies2 = checkInMainScreenCardsCopies;
                    AddressCard addressCardCopies = checkInMainScreenCardsCopies2 != null ? checkInMainScreenCardsCopies2.getAddressCardCopies() : null;
                    CheckInMainScreenCopies checkInMainScreenCopies3 = checkInMainScreenCopies;
                    CheckInScreenKt.CheckInAddress(checkInAddressInfo, addressCardCopies, checkInMainScreenCopies3 != null ? checkInMainScreenCopies3.getCommonCopies() : null, function0, checkInMainError, mVar, 0);
                    mVar.q();
                } else if (checkInInfo instanceof CheckInInfo.CheckInCreditCard) {
                    mVar.s(-56560500);
                    CheckInInfo.CheckInCreditCard checkInCreditCard = (CheckInInfo.CheckInCreditCard) checkInInfo;
                    CheckInMainScreenCardsCopies checkInMainScreenCardsCopies3 = checkInMainScreenCardsCopies;
                    CreditCardContainer creditCardCopies = checkInMainScreenCardsCopies3 != null ? checkInMainScreenCardsCopies3.getCreditCardCopies() : null;
                    CheckInMainScreenCopies checkInMainScreenCopies4 = checkInMainScreenCopies;
                    CheckInScreenKt.CheckInCreditCard(checkInCreditCard, creditCardCopies, checkInMainScreenCopies4 != null ? checkInMainScreenCopies4.getCommonCopies() : null, function1, checkInMainError, mVar, 0);
                    mVar.q();
                } else if (checkInInfo instanceof CheckInInfo.CheckInPinInfo) {
                    mVar.s(-1752964531);
                    CheckInMainScreenCardsCopies checkInMainScreenCardsCopies4 = checkInMainScreenCardsCopies;
                    PinsCopiesCard guestPinsCard = checkInMainScreenCardsCopies4 != null ? checkInMainScreenCardsCopies4.getGuestPinsCard() : null;
                    CheckInMainScreenCopies checkInMainScreenCopies5 = checkInMainScreenCopies;
                    CheckInScreenKt.CheckInPinInfo((CheckInInfo.CheckInPinInfo) checkInInfo, guestPinsCard, checkInMainScreenCopies5 != null ? checkInMainScreenCopies5.getCommonCopies() : null, function2, checkInMainError, mVar, 0);
                    mVar.q();
                } else if (checkInInfo instanceof CheckInInfo.CheckInArrivalTime) {
                    mVar.s(-1752565623);
                    CheckInInfo.CheckInArrivalTime checkInArrivalTime = (CheckInInfo.CheckInArrivalTime) checkInInfo;
                    if (checkInArrivalTime.getShowArrivalTime()) {
                        mVar.s(-1752513326);
                        CheckInMainScreenCardsCopies checkInMainScreenCardsCopies5 = checkInMainScreenCardsCopies;
                        ArrivalTimeCard arrivalTimeCardCopies = checkInMainScreenCardsCopies5 != null ? checkInMainScreenCardsCopies5.getArrivalTimeCardCopies() : null;
                        CheckInMainScreenCopies checkInMainScreenCopies6 = checkInMainScreenCopies;
                        CheckInArrivalTimeCardKt.CheckInArrivalTime(checkInArrivalTime, arrivalTimeCardCopies, checkInMainScreenCopies6 != null ? checkInMainScreenCopies6.getCommonCopies() : null, function3, checkInMainError, mVar, 0);
                    } else {
                        mVar.s(-1769886718);
                    }
                    mVar.q();
                    mVar.q();
                } else if (checkInInfo instanceof CheckInInfo.CheckInMessaging) {
                    mVar.s(-1751982916);
                    CheckInInfo.CheckInMessaging checkInMessaging = (CheckInInfo.CheckInMessaging) checkInInfo;
                    CheckInMainScreenCardsCopies checkInMainScreenCardsCopies6 = checkInMainScreenCardsCopies;
                    ResortMessagingCard resortMessagingCardCopies = checkInMainScreenCardsCopies6 != null ? checkInMainScreenCardsCopies6.getResortMessagingCardCopies() : null;
                    CheckInMainScreenCopies checkInMainScreenCopies7 = checkInMainScreenCopies;
                    CheckInScreenKt.CheckInMessagingInfo(checkInMessaging, resortMessagingCardCopies, checkInMainScreenCopies7 != null ? checkInMainScreenCopies7.getCommonCopies() : null, str, function4, checkInMainError, mVar, 0);
                    mVar.q();
                } else {
                    if (!(checkInInfo instanceof CheckInInfo.CheckInOptionals)) {
                        mVar.s(-56587058);
                        mVar.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVar.s(-1751473834);
                    CheckInInfo.CheckInOptionals checkInOptionals = (CheckInInfo.CheckInOptionals) checkInInfo;
                    if (checkInOptionals.getShowRoomRequest() || checkInOptionals.getShowPetsSection()) {
                        mVar.s(-1751368403);
                        CheckInMainScreenCardsCopies checkInMainScreenCardsCopies7 = checkInMainScreenCardsCopies;
                        RoomRequestCardCopies roomRequestCardCopies = checkInMainScreenCardsCopies7 != null ? checkInMainScreenCardsCopies7.getRoomRequestCardCopies() : null;
                        CheckInMainScreenCardsCopies checkInMainScreenCardsCopies8 = checkInMainScreenCardsCopies;
                        PetPolicyCardCopies petPolicyCardCopies = checkInMainScreenCardsCopies8 != null ? checkInMainScreenCardsCopies8.getPetPolicyCardCopies() : null;
                        CheckInMainScreenCopies checkInMainScreenCopies8 = checkInMainScreenCopies;
                        CheckInScreenKt.CheckInOptional(checkInOptionals, roomRequestCardCopies, petPolicyCardCopies, checkInMainScreenCopies8 != null ? checkInMainScreenCopies8.getCommonCopies() : null, function5, function6, mVar, 0);
                    } else {
                        mVar.s(-1769886718);
                    }
                    mVar.q();
                    mVar.q();
                }
                mVar.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
            }
        }));
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-2056121077, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g6
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CheckInScreenKt.CheckInList$lambda$1$0$3(checkInMainScreenCopies, function7, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-33391166, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h6
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CheckInScreenKt.CheckInList$lambda$1$0$4(checkInMainScreenCopies, function8, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object CheckInList$lambda$1$0$0(CheckInInfo checkInInfo) {
        Intrinsics.checkNotNullParameter(checkInInfo, "it");
        return Integer.valueOf(checkInInfo.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object CheckInList$lambda$1$0$1(CheckInInfo checkInInfo) {
        Intrinsics.checkNotNullParameter(checkInInfo, "it");
        return checkInInfo.getContentType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInList$lambda$1$0$3(CheckInMainScreenCopies checkInMainScreenCopies, final Function0 function0, i0.h hVar, n1.m mVar, int i) {
        TermsAndConditionsCopies checkInMainTermsAndConditionsCtaCopies;
        TermsAndConditionsCopies checkInMainTermsAndConditionsCtaCopies2;
        TermsAndConditionsCopies checkInMainTermsAndConditionsCtaCopies3;
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2056121077, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInList.<anonymous>.<anonymous>.<anonymous> (CheckInScreen.kt:432)");
            }
            String termsConditionsLinkText = null;
            String title = (checkInMainScreenCopies == null || (checkInMainTermsAndConditionsCtaCopies3 = checkInMainScreenCopies.getCheckInMainTermsAndConditionsCtaCopies()) == null) ? null : checkInMainTermsAndConditionsCtaCopies3.getTitle();
            String str = title == null ? "" : title;
            String description = (checkInMainScreenCopies == null || (checkInMainTermsAndConditionsCtaCopies2 = checkInMainScreenCopies.getCheckInMainTermsAndConditionsCtaCopies()) == null) ? null : checkInMainTermsAndConditionsCtaCopies2.getDescription();
            String str2 = description == null ? "" : description;
            if (checkInMainScreenCopies != null && (checkInMainTermsAndConditionsCtaCopies = checkInMainScreenCopies.getCheckInMainTermsAndConditionsCtaCopies()) != null) {
                termsConditionsLinkText = checkInMainTermsAndConditionsCtaCopies.getTermsConditionsLinkText();
            }
            String str3 = termsConditionsLinkText == null ? "" : termsConditionsLinkText;
            boolean zChanged = mVar.changed(function0);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.d6
                    public final Object invoke() {
                        return CheckInScreenKt.CheckInList$lambda$1$0$3$0$0(function0);
                    }
                };
                mVar.G(objN);
            }
            CheckInTermsKt.CheckInTerms(str, str2, str3, (Function0) objN, mVar, 0, 0);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.n(androidx.compose.ui.e.a, x3.h.h(16)), mVar, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInList$lambda$1$0$3$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInList$lambda$1$0$4(final CheckInMainScreenCopies checkInMainScreenCopies, final Function0 function0, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-33391166, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInList.<anonymous>.<anonymous>.<anonymous> (CheckInScreen.kt:442)");
            }
            gf.c(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(88)), (androidx.compose.ui.graphics.x1) null, e3.a.a(R.color.vista_tertiary_gradient_bottom, mVar, 0), 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(600338397, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.k6
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInList$lambda$1$0$4$0(checkInMainScreenCopies, function0, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 12582918, 122);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInList$lambda$1$0$4$0(CheckInMainScreenCopies checkInMainScreenCopies, Function0 function0, n1.m mVar, int i) {
        MainScreen checkInMainScreenCopies2;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(600338397, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInScreen.kt:448)");
            }
            String primaryButtonText = (checkInMainScreenCopies == null || (checkInMainScreenCopies2 = checkInMainScreenCopies.getCheckInMainScreenCopies()) == null) ? null : checkInMainScreenCopies2.getPrimaryButtonText();
            if (primaryButtonText == null) {
                primaryButtonText = "";
            }
            CheckInButtonKt.CheckInButton(function0, primaryButtonText, androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(56)), ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(16), 1, (Object) null), null, mVar, 384, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInList$lambda$2(androidx.compose.ui.e eVar, List list, CheckInMainScreenCardsCopies checkInMainScreenCardsCopies, CheckInMainScreenCopies checkInMainScreenCopies, CheckInMainError checkInMainError, String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, Function0 function8, int i, int i2, int i3, n1.m mVar, int i4) {
        CheckInList(eVar, list, checkInMainScreenCardsCopies, checkInMainScreenCopies, checkInMainError, str, function0, function1, function2, function3, function4, function5, function6, function7, function8, mVar, n1.b3.a(i | 1), n1.b3.a(i2), i3);
        return Unit.INSTANCE;
    }

    private static final void CheckInListPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1577670123);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1577670123, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInListPreview (CheckInScreen.kt:912)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInScreenKt.INSTANCE.m340getLambda$262733844$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.w5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInListPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInListPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInListPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInMessagingInfo(@NotNull final CheckInInfo.CheckInMessaging checkInMessaging, @Nullable final ResortMessagingCard resortMessagingCard, @Nullable final CheckInStaticCopiesCommons checkInStaticCopiesCommons, @NotNull final String str, @NotNull final Function0<Unit> function0, @Nullable final CheckInMainError checkInMainError, @Nullable n1.m mVar, final int i) {
        int i2;
        ResortMessagingCard resortMessagingCard2;
        CheckInMainError checkInMainError2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(checkInMessaging, "checkInMessagingInfo");
        Intrinsics.checkNotNullParameter(str, "messagingPreselections");
        Intrinsics.checkNotNullParameter(function0, "onResortMessagingClick");
        n1.m mVarA = mVar.A(-818087382);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(checkInMessaging) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            resortMessagingCard2 = resortMessagingCard;
            i2 |= mVarA.changed(resortMessagingCard2) ? 32 : 16;
        } else {
            resortMessagingCard2 = resortMessagingCard;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(checkInStaticCopiesCommons) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((196608 & i) == 0) {
            checkInMainError2 = checkInMainError;
            i2 |= mVarA.changed(checkInMainError2) ? 131072 : 65536;
        } else {
            checkInMainError2 = checkInMainError;
        }
        if (mVarA.e((74899 & i2) != 74898, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-818087382, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInMessagingInfo (CheckInScreen.kt:697)");
            }
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(32), 7, (Object) null);
            v1.b bVarE = v1.v.e(-1411944452, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p7
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInMessagingInfo$lambda$0(checkInMessaging, checkInStaticCopiesCommons, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54);
            final ResortMessagingCard resortMessagingCard3 = resortMessagingCard2;
            final CheckInMainError checkInMainError3 = checkInMainError2;
            v1.b bVarE2 = v1.v.e(-1157096053, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q7
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInScreenKt.CheckInMessagingInfo$lambda$1(resortMessagingCard3, checkInMessaging, str, checkInMainError3, checkInStaticCopiesCommons, function0, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54);
            mVar2 = mVarA;
            CheckInCardKt.CheckInCard(bVarE, bVarE2, eVarR, mVar2, 438, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInMessagingInfo$lambda$2(checkInMessaging, resortMessagingCard, checkInStaticCopiesCommons, str, function0, checkInMainError, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInMessagingInfo$lambda$0(CheckInInfo.CheckInMessaging checkInMessaging, CheckInStaticCopiesCommons checkInStaticCopiesCommons, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1411944452, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInMessagingInfo.<anonymous> (CheckInScreen.kt:701)");
            }
            StatusHeader(checkInMessaging.isCompleted(), checkInStaticCopiesCommons != null ? checkInStaticCopiesCommons.getCardStatus() : null, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:63:0x0148  */
    public static final Unit CheckInMessagingInfo$lambda$1(final ResortMessagingCard resortMessagingCard, final CheckInInfo.CheckInMessaging checkInMessaging, String str, CheckInMainError checkInMainError, final CheckInStaticCopiesCommons checkInStaticCopiesCommons, final Function0 function0, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        String descriptionNotSelected;
        Intrinsics.checkNotNullParameter(f0Var, "$this$CheckInCard");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1157096053, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInMessagingInfo.<anonymous> (CheckInScreen.kt:707)");
            }
            String title = resortMessagingCard != null ? resortMessagingCard.getTitle() : null;
            if (title == null) {
                title = "";
            }
            if (checkInMessaging.isEmailAuthorized() && checkInMessaging.isPhoneAuthorized()) {
                descriptionNotSelected = resortMessagingCard != null ? resortMessagingCard.getDescriptionSelectedBoth() : null;
                if (descriptionNotSelected == null) {
                    descriptionNotSelected = "";
                }
            } else if (checkInMessaging.isEmailAuthorized() || checkInMessaging.isPhoneAuthorized()) {
                descriptionNotSelected = str;
            } else {
                descriptionNotSelected = resortMessagingCard != null ? resortMessagingCard.getDescriptionNotSelected() : null;
                if (descriptionNotSelected == null) {
                    descriptionNotSelected = "";
                }
            }
            MessagingCardContent(title, descriptionNotSelected, v1.v.e(1105295023, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z5
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInScreenKt.CheckInMessagingInfo$lambda$1$0(checkInMessaging, checkInStaticCopiesCommons, resortMessagingCard, function0, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 384);
            if ((checkInMainError != null ? checkInMainError.getType() : null) instanceof CheckInMainErrorType.IncompleteCheckInInfoError) {
                Boolean boolIsCompleted = checkInMessaging.isCompleted();
                Intrinsics.checkNotNull(boolIsCompleted);
                if (boolIsCompleted.booleanValue()) {
                    mVar.s(330383575);
                } else {
                    mVar.s(360146706);
                    float f = 16;
                    androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(androidx.compose.ui.e.a, x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f), x3.h.h(f), 2, (Object) null);
                    x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVar, 0);
                    int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
                    n1.i0 i0VarF = mVar.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarR);
                    z2.g.a aVar = z2.g.k0;
                    Function0 function0A = aVar.a();
                    if (mVar.B() == null) {
                        n1.h.d();
                    }
                    mVar.k();
                    if (mVar.z()) {
                        mVar.T(function0A);
                    } else {
                        mVar.g();
                    }
                    n1.m mVarA = n1.z4.a(mVar);
                    n1.z4.b(mVarA, d0VarB, aVar.e());
                    n1.z4.b(mVarA, i0VarF, aVar.g());
                    Function2 function2B = aVar.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    n1.z4.b(mVarA, eVarE, aVar.f());
                    androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                    CheckInTextFieldKt.SupportingError(resortMessagingCard != null ? resortMessagingCard.getRequiredError() : null, mVar, 0, 0);
                    mVar.i();
                }
            } else {
                mVar.s(330383575);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInMessagingInfo$lambda$1$0(CheckInInfo.CheckInMessaging checkInMessaging, CheckInStaticCopiesCommons checkInStaticCopiesCommons, ResortMessagingCard resortMessagingCard, Function0 function0, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$MessagingCardContent");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1105295023, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInMessagingInfo.<anonymous>.<anonymous> (CheckInScreen.kt:721)");
            }
            Boolean boolIsCompleted = checkInMessaging.isCompleted();
            CardButtonsCopies cardButtons = checkInStaticCopiesCommons != null ? checkInStaticCopiesCommons.getCardButtons() : null;
            String primaryButtonText = resortMessagingCard != null ? resortMessagingCard.getPrimaryButtonText() : null;
            if (primaryButtonText == null) {
                primaryButtonText = "";
            }
            CheckInCardButton(boolIsCompleted, null, cardButtons, primaryButtonText, function0, mVar, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInMessagingInfo$lambda$2(CheckInInfo.CheckInMessaging checkInMessaging, ResortMessagingCard resortMessagingCard, CheckInStaticCopiesCommons checkInStaticCopiesCommons, String str, Function0 function0, CheckInMainError checkInMainError, int i, n1.m mVar, int i2) {
        CheckInMessagingInfo(checkInMessaging, resortMessagingCard, checkInStaticCopiesCommons, str, function0, checkInMainError, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInOptional(@NotNull final CheckInInfo.CheckInOptionals checkInOptionals, @Nullable final RoomRequestCardCopies roomRequestCardCopies, @Nullable final PetPolicyCardCopies petPolicyCardCopies, @Nullable final CheckInStaticCopiesCommons checkInStaticCopiesCommons, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @Nullable n1.m mVar, final int i) {
        int i2;
        RoomRequestCardCopies roomRequestCardCopies2;
        PetPolicyCardCopies petPolicyCardCopies2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(checkInOptionals, "checkInOptionals");
        Intrinsics.checkNotNullParameter(function0, "onPetPolicyCardClick");
        Intrinsics.checkNotNullParameter(function1, "onRoomRequestCardClick");
        n1.m mVarA = mVar.A(372010582);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(checkInOptionals) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            roomRequestCardCopies2 = roomRequestCardCopies;
            i2 |= mVarA.changed(roomRequestCardCopies2) ? 32 : 16;
        } else {
            roomRequestCardCopies2 = roomRequestCardCopies;
        }
        if ((i & 384) == 0) {
            petPolicyCardCopies2 = petPolicyCardCopies;
            i2 |= mVarA.changed(petPolicyCardCopies2) ? 256 : 128;
        } else {
            petPolicyCardCopies2 = petPolicyCardCopies;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(checkInStaticCopiesCommons) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function1) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i2) != 74898, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(372010582, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInOptional (CheckInScreen.kt:821)");
            }
            final RoomRequestCardCopies roomRequestCardCopies3 = roomRequestCardCopies2;
            final PetPolicyCardCopies petPolicyCardCopies3 = petPolicyCardCopies2;
            mVar2 = mVarA;
            CheckInCardKt.CheckInCard(v1.v.e(-253669564, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInOptional$lambda$0(checkInStaticCopiesCommons, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), v1.v.e(-1567194283, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.u5
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInScreenKt.CheckInOptional$lambda$1(checkInOptionals, roomRequestCardCopies3, petPolicyCardCopies3, checkInStaticCopiesCommons, function1, function0, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), androidx.compose.foundation.layout.p2.r(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(32), 7, (Object) null), mVar2, 438, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.v5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInOptional$lambda$2(checkInOptionals, roomRequestCardCopies, petPolicyCardCopies, checkInStaticCopiesCommons, function0, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInOptional$lambda$0(CheckInStaticCopiesCommons checkInStaticCopiesCommons, n1.m mVar, int i) {
        CardStatusCopies cardStatus;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-253669564, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInOptional.<anonymous> (CheckInScreen.kt:825)");
            }
            String optional = (checkInStaticCopiesCommons == null || (cardStatus = checkInStaticCopiesCommons.getCardStatus()) == null) ? null : cardStatus.getOptional();
            if (optional == null) {
                optional = "";
            }
            CheckInStatusHeaderKt.OptionalStatusHeader(optional, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:66:0x017f A[PHI: r14
  0x017f: PHI (r14v3 java.lang.String) = (r14v1 java.lang.String), (r14v4 java.lang.String), (r14v6 java.lang.String), (r14v8 java.lang.String) binds: [B:77:0x0199, B:73:0x0190, B:69:0x0187, B:64:0x017c] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Unit CheckInOptional$lambda$1(final CheckInInfo.CheckInOptionals checkInOptionals, RoomRequestCardCopies roomRequestCardCopies, PetPolicyCardCopies petPolicyCardCopies, final CheckInStaticCopiesCommons checkInStaticCopiesCommons, final Function0 function0, final Function0 function1, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        String descriptionNoSelected;
        String descriptionNoSelected2;
        Intrinsics.checkNotNullParameter(f0Var, "$this$CheckInCard");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1567194283, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInOptional.<anonymous> (CheckInScreen.kt:830)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarA, aVar2.e());
            n1.z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            String str = "";
            if (checkInOptionals.getShowRoomRequest()) {
                mVar.s(147339013);
                String title = roomRequestCardCopies != null ? roomRequestCardCopies.getTitle() : null;
                if (title == null) {
                    title = "";
                }
                if (checkInOptionals.isCompletedRoomRequest()) {
                    descriptionNoSelected2 = CollectionsKt.joinToString$default(checkInOptionals.getRoomRequest(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                } else {
                    descriptionNoSelected2 = roomRequestCardCopies != null ? roomRequestCardCopies.getDescriptionNoSelected() : null;
                    if (descriptionNoSelected2 == null) {
                        descriptionNoSelected2 = "";
                    }
                }
                RoomRequestsCardContent(title, descriptionNoSelected2, v1.v.e(1398454043, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j7
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInScreenKt.CheckInOptional$lambda$1$0$0(checkInOptionals, checkInStaticCopiesCommons, function0, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVar, 54), mVar, 384);
            } else {
                mVar.s(114306839);
            }
            mVar.q();
            if (checkInOptionals.getShowRoomRequest() && checkInOptionals.getShowPetsSection()) {
                mVar.s(148191947);
                i1.f6.c(androidx.compose.foundation.layout.p2.p(aVar, x3.h.h(16), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, e3.a.a(R.color.checkout_line_divider_color, mVar, 0), mVar, 6, 2);
            } else {
                mVar.s(114306839);
            }
            mVar.q();
            if (checkInOptionals.getShowPetsSection()) {
                mVar.s(148507031);
                String title2 = petPolicyCardCopies != null ? petPolicyCardCopies.getTitle() : null;
                if (title2 == null) {
                    title2 = "";
                }
                if (Intrinsics.areEqual(checkInOptionals.isCompleted(), Boolean.TRUE)) {
                    int petsRegistered = checkInOptionals.getPetsRegistered();
                    if (petsRegistered == 1) {
                        descriptionNoSelected = petPolicyCardCopies != null ? petPolicyCardCopies.getDescriptionOneDogSelected() : null;
                        if (descriptionNoSelected != null) {
                            str = descriptionNoSelected;
                        }
                    } else if (petsRegistered != 2) {
                        descriptionNoSelected = petPolicyCardCopies != null ? petPolicyCardCopies.getDescriptionNoSelected() : null;
                        if (descriptionNoSelected != null) {
                            str = descriptionNoSelected;
                        }
                    } else {
                        descriptionNoSelected = petPolicyCardCopies != null ? petPolicyCardCopies.getDescriptionTwoDogSelected() : null;
                        if (descriptionNoSelected != null) {
                            str = descriptionNoSelected;
                        }
                    }
                } else {
                    descriptionNoSelected = petPolicyCardCopies != null ? petPolicyCardCopies.getDescriptionNoSelected() : null;
                    if (descriptionNoSelected != null) {
                        str = descriptionNoSelected;
                    }
                }
                PetsCardContent(title2, str, v1.v.e(-1541903746, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.k7
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInScreenKt.CheckInOptional$lambda$1$0$1(checkInOptionals, checkInStaticCopiesCommons, function1, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVar, 54), mVar, 384);
            } else {
                mVar.s(114306839);
            }
            mVar.q();
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInOptional$lambda$1$0$0(CheckInInfo.CheckInOptionals checkInOptionals, CheckInStaticCopiesCommons checkInStaticCopiesCommons, Function0 function0, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$RoomRequestsCardContent");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1398454043, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInOptional.<anonymous>.<anonymous>.<anonymous> (CheckInScreen.kt:840)");
            }
            CheckInCardButtonOptional(Boolean.valueOf(checkInOptionals.isCompletedRoomRequest()), checkInStaticCopiesCommons != null ? checkInStaticCopiesCommons.getCardButtons() : null, null, function0, mVar, 0, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInOptional$lambda$1$0$1(CheckInInfo.CheckInOptionals checkInOptionals, CheckInStaticCopiesCommons checkInStaticCopiesCommons, Function0 function0, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$PetsCardContent");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1541903746, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInOptional.<anonymous>.<anonymous>.<anonymous> (CheckInScreen.kt:866)");
            }
            CheckInCardButtonOptional(Boolean.valueOf(checkInOptionals.getPetsRegistered() > 0), checkInStaticCopiesCommons != null ? checkInStaticCopiesCommons.getCardButtons() : null, null, function0, mVar, 0, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInOptional$lambda$2(CheckInInfo.CheckInOptionals checkInOptionals, RoomRequestCardCopies roomRequestCardCopies, PetPolicyCardCopies petPolicyCardCopies, CheckInStaticCopiesCommons checkInStaticCopiesCommons, Function0 function0, Function0 function1, int i, n1.m mVar, int i2) {
        CheckInOptional(checkInOptionals, roomRequestCardCopies, petPolicyCardCopies, checkInStaticCopiesCommons, function0, function1, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInPinInfo(@NotNull final CheckInInfo.CheckInPinInfo checkInPinInfo, @Nullable final PinsCopiesCard pinsCopiesCard, @Nullable final CheckInStaticCopiesCommons checkInStaticCopiesCommons, @NotNull final Function0<Unit> function0, @Nullable final CheckInMainError checkInMainError, @Nullable n1.m mVar, final int i) {
        int i2;
        PinsCopiesCard pinsCopiesCard2;
        CheckInMainError checkInMainError2;
        Intrinsics.checkNotNullParameter(checkInPinInfo, "checkInPinInfo");
        Intrinsics.checkNotNullParameter(function0, "onPinsCardClick");
        n1.m mVarA = mVar.A(-1728323549);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(checkInPinInfo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            pinsCopiesCard2 = pinsCopiesCard;
            i2 |= mVarA.changed(pinsCopiesCard2) ? 32 : 16;
        } else {
            pinsCopiesCard2 = pinsCopiesCard;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(checkInStaticCopiesCommons) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            checkInMainError2 = checkInMainError;
            i2 |= mVarA.changed(checkInMainError2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        } else {
            checkInMainError2 = checkInMainError;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1728323549, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinInfo (CheckInScreen.kt:631)");
            }
            final PinsCopiesCard pinsCopiesCard3 = pinsCopiesCard2;
            final CheckInMainError checkInMainError3 = checkInMainError2;
            CheckInCardKt.CheckInCard(v1.v.e(2044326645, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.f7
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInPinInfo$lambda$0(checkInPinInfo, checkInStaticCopiesCommons, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), v1.v.e(166182404, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g7
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInScreenKt.CheckInPinInfo$lambda$1(pinsCopiesCard3, checkInPinInfo, checkInMainError3, checkInStaticCopiesCommons, function0, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), androidx.compose.foundation.layout.p2.r(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(20), 7, (Object) null), mVarA, 438, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i7
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInPinInfo$lambda$2(checkInPinInfo, pinsCopiesCard, checkInStaticCopiesCommons, function0, checkInMainError, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinInfo$lambda$0(CheckInInfo.CheckInPinInfo checkInPinInfo, CheckInStaticCopiesCommons checkInStaticCopiesCommons, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2044326645, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinInfo.<anonymous> (CheckInScreen.kt:635)");
            }
            StatusHeader(checkInPinInfo.isCompleted(), checkInStaticCopiesCommons != null ? checkInStaticCopiesCommons.getCardStatus() : null, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x008e A[PHI: r7
  0x008e: PHI (r7v4 java.lang.String) = (r7v3 java.lang.String), (r7v13 java.lang.String), (r7v15 java.lang.String) binds: [B:27:0x0054, B:40:0x0081, B:44:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x016b  */
    public static final Unit CheckInPinInfo$lambda$1(final PinsCopiesCard pinsCopiesCard, final CheckInInfo.CheckInPinInfo checkInPinInfo, CheckInMainError checkInMainError, final CheckInStaticCopiesCommons checkInStaticCopiesCommons, final Function0 function0, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        String str;
        Intrinsics.checkNotNullParameter(f0Var, "$this$CheckInCard");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(166182404, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinInfo.<anonymous> (CheckInScreen.kt:641)");
            }
            String title = pinsCopiesCard != null ? pinsCopiesCard.getTitle() : null;
            if (title == null) {
                title = "";
            }
            String descriptionPinsSet = pinsCopiesCard != null ? pinsCopiesCard.getDescriptionPinsSet() : null;
            if (descriptionPinsSet == null) {
                descriptionPinsSet = "";
            }
            if (!Intrinsics.areEqual(checkInPinInfo.isCompleted(), Boolean.TRUE)) {
                descriptionPinsSet = null;
            }
            if (descriptionPinsSet == null) {
                StringUtils stringUtils = StringUtils.INSTANCE;
                String decriptionNotAllPinsSet = pinsCopiesCard != null ? pinsCopiesCard.getDecriptionNotAllPinsSet() : null;
                if (decriptionNotAllPinsSet == null) {
                    decriptionNotAllPinsSet = "";
                }
                descriptionPinsSet = stringUtils.formatStaticString(decriptionNotAllPinsSet, String.valueOf(checkInPinInfo.getPinsLeft()));
                if (checkInPinInfo.getPinsLeft() == 0 || checkInPinInfo.getPinsLeft() == checkInPinInfo.getPinsTotal()) {
                    descriptionPinsSet = null;
                }
                if (descriptionPinsSet == null) {
                    descriptionPinsSet = pinsCopiesCard != null ? pinsCopiesCard.getDescriptionNeedPins() : null;
                    str = descriptionPinsSet != null ? descriptionPinsSet : "";
                }
            }
            PinCardContent(title, str, v1.v.e(332058681, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.l7
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInScreenKt.CheckInPinInfo$lambda$1$2(checkInPinInfo, pinsCopiesCard, checkInStaticCopiesCommons, function0, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 384);
            if ((checkInMainError != null ? checkInMainError.getType() : null) instanceof CheckInMainErrorType.IncompleteCheckInInfoError) {
                Boolean boolIsCompleted = checkInPinInfo.isCompleted();
                Intrinsics.checkNotNull(boolIsCompleted);
                if (boolIsCompleted.booleanValue()) {
                    mVar.s(-1383343650);
                } else {
                    mVar.s(-1355933729);
                    float f = 16;
                    androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(androidx.compose.ui.e.a, x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f), x3.h.h(f), 2, (Object) null);
                    x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVar, 0);
                    int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
                    n1.i0 i0VarF = mVar.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarR);
                    z2.g.a aVar = z2.g.k0;
                    Function0 function0A = aVar.a();
                    if (mVar.B() == null) {
                        n1.h.d();
                    }
                    mVar.k();
                    if (mVar.z()) {
                        mVar.T(function0A);
                    } else {
                        mVar.g();
                    }
                    n1.m mVarA = n1.z4.a(mVar);
                    n1.z4.b(mVarA, d0VarB, aVar.e());
                    n1.z4.b(mVarA, i0VarF, aVar.g());
                    Function2 function2B = aVar.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    n1.z4.b(mVarA, eVarE, aVar.f());
                    androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                    CheckInTextFieldKt.SupportingError(pinsCopiesCard != null ? pinsCopiesCard.getRequiredError() : null, mVar, 0, 0);
                    mVar.i();
                }
            } else {
                mVar.s(-1383343650);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinInfo$lambda$1$2(CheckInInfo.CheckInPinInfo checkInPinInfo, PinsCopiesCard pinsCopiesCard, CheckInStaticCopiesCommons checkInStaticCopiesCommons, Function0 function0, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(f3Var, "$this$PinCardContent");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(332058681, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinInfo.<anonymous>.<anonymous> (CheckInScreen.kt:653)");
            }
            if (Intrinsics.areEqual(checkInPinInfo.isCompleted(), Boolean.FALSE)) {
                mVar.s(1050679370);
                Boolean boolIsCompleted = checkInPinInfo.isCompleted();
                boolIsCompleted.booleanValue();
                String primaryButtonText = pinsCopiesCard != null ? pinsCopiesCard.getPrimaryButtonText() : null;
                if (primaryButtonText == null) {
                    primaryButtonText = "";
                }
                mVar2 = mVar;
                CheckInCardButton(boolIsCompleted, null, checkInStaticCopiesCommons != null ? checkInStaticCopiesCommons.getCardButtons() : null, primaryButtonText, function0, mVar2, 0, 2);
            } else {
                mVar2 = mVar;
                mVar2.s(1023745609);
            }
            mVar2.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinInfo$lambda$2(CheckInInfo.CheckInPinInfo checkInPinInfo, PinsCopiesCard pinsCopiesCard, CheckInStaticCopiesCommons checkInStaticCopiesCommons, Function0 function0, CheckInMainError checkInMainError, int i, n1.m mVar, int i2) {
        CheckInPinInfo(checkInPinInfo, pinsCopiesCard, checkInStaticCopiesCommons, function0, checkInMainError, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CheckInReservationInfo(final String str, final String str2, final String str3, final String str4, final CheckInMainError checkInMainError, n1.m mVar, final int i) {
        String str5;
        int i2;
        n1.m mVarA = mVar.A(1289242691);
        if ((i & 6) == 0) {
            str5 = str;
            i2 = (mVarA.changed(str5) ? 4 : 2) | i;
        } else {
            str5 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(str4) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.changed(checkInMainError) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1289242691, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInReservationInfo (CheckInScreen.kt:761)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(16), ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(24), 5, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar2.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = n1.z4.a(mVarA);
            n1.z4.b(mVarA2, d0VarA, aVar3.e());
            n1.z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            jg.j(str5, androidx.compose.foundation.layout.p2.r(aVar, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), 7, (Object) null), e3.a.a(R.color.vista_label, mVarA, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().s(), mVarA, (i2 & 14) | 48, 0, 131064);
            jg.j(str2, androidx.compose.foundation.layout.p2.r(aVar, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(4), 7, (Object) null), e3.a.a(R.color.vista_on_surface, mVarA, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().o(), mVarA, ((i2 >> 3) & 14) | 48, 0, 131064);
            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(jVar.j(), aVar2.l(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, aVar);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = n1.z4.a(mVarA);
            n1.z4.b(mVarA3, d0VarB, aVar3.e());
            n1.z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            n1.z4.b(mVarA3, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            jg.j(str3, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface, mVarA, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().e(), mVarA, (i2 >> 6) & 14, 0, 131066);
            float f = 12;
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.p(aVar, x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null), x3.h.h(1)), x3.h.h(21)), e3.a.a(R.color.vista_divider, mVarA, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), mVarA, 0);
            jg.j(str4, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface, mVarA, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().e(), mVarA, (i2 >> 9) & 14, 0, 131066);
            mVarA = mVarA;
            mVarA.i();
            CheckInMainErrorType type = checkInMainError != null ? checkInMainError.getType() : null;
            if (Intrinsics.areEqual(type, CheckInMainErrorType.DpayError.INSTANCE)) {
                mVarA.s(-852546595);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA, 6);
                String message = checkInMainError.getMessage();
                CheckInErrorBannerKt.CheckInErrorBanner(message == null ? "" : message, null, null, null, null, mVarA, 0, 30);
                mVarA.q();
            } else if (Intrinsics.areEqual(type, CheckInMainErrorType.IncompleteCheckInInfoError.INSTANCE)) {
                mVarA.s(-852332323);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.r(aVar, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVarA, 6);
                String message2 = checkInMainError.getMessage();
                CheckInErrorBannerKt.CheckInErrorBanner(message2 == null ? "" : message2, null, null, null, null, mVarA, 0, 30);
                mVarA.q();
            } else {
                mVarA.s(-852165357);
                mVarA.q();
            }
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.m6
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInReservationInfo$lambda$1(str, str2, str3, str4, checkInMainError, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInReservationInfo$lambda$1(String str, String str2, String str3, String str4, CheckInMainError checkInMainError, int i, n1.m mVar, int i2) {
        CheckInReservationInfo(str, str2, str3, str4, checkInMainError, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01ad  */
    public static final void CheckInScreen(@Nullable CheckInViewModel checkInViewModel, @NotNull final CheckInArguments checkInArguments, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @NotNull final Function0<Unit> function2, @NotNull final Function0<Unit> function3, @NotNull final Function0<Unit> function4, @NotNull final Function0<Unit> function5, @NotNull final Function0<Unit> function6, @NotNull final Function0<Unit> function7, @NotNull final Function1<? super String, Unit> function8, @NotNull final Function0<Unit> function9, @NotNull final Function0<Unit> function10, @NotNull final Function0<Unit> function11, @Nullable n1.m mVar, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        n1.m mVar2;
        final CheckInViewModel checkInViewModel2;
        n1.m mVar3;
        final CheckInViewModel checkInViewModel3;
        Intrinsics.checkNotNullParameter(checkInArguments, "checkInArguments");
        Intrinsics.checkNotNullParameter(function0, "onCreditCardClick");
        Intrinsics.checkNotNullParameter(function1, "onPinsCardClick");
        Intrinsics.checkNotNullParameter(function2, "onPetPolicyCardClick");
        Intrinsics.checkNotNullParameter(function3, "onRoomRequestCardClick");
        Intrinsics.checkNotNullParameter(function4, "onResortMessagingClick");
        Intrinsics.checkNotNullParameter(function5, "onAddressCardClick");
        Intrinsics.checkNotNullParameter(function6, "onArrivalTimeClick");
        Intrinsics.checkNotNullParameter(function7, "onTermsAndConditionsClick");
        Intrinsics.checkNotNullParameter(function8, "onNavigateToUrl");
        Intrinsics.checkNotNullParameter(function9, "onBack");
        Intrinsics.checkNotNullParameter(function10, "onExitCheckIn");
        Intrinsics.checkNotNullParameter(function11, "onSuccessCheckIn");
        n1.m mVarA = mVar.A(-238371360);
        if ((i & 6) == 0) {
            i4 = i | (((i3 & 1) == 0 && mVarA.P(checkInViewModel)) ? 4 : 2);
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= mVarA.changed(checkInArguments) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= mVarA.P(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= mVarA.P(function3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= mVarA.P(function4) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= mVarA.P(function5) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= mVarA.P(function6) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i4 |= mVarA.P(function7) ? 536870912 : 268435456;
        }
        int i6 = i4;
        if ((i2 & 6) == 0) {
            i5 = i2 | (mVarA.P(function8) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= mVarA.P(function9) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= mVarA.P(function10) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= mVarA.P(function11) ? 2048 : 1024;
        }
        int i7 = i5;
        if (mVarA.e(((i6 & 306783379) == 306783378 && (i7 & 1171) == 1170) ? false : true, i6 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i3 & 1) != 0) {
                    i6 &= -15;
                    checkInViewModel3 = checkInViewModel;
                    mVar3 = mVarA;
                } else {
                    mVar3 = mVarA;
                    checkInViewModel3 = checkInViewModel;
                }
            } else if ((i3 & 1) != 0) {
                androidx.lifecycle.u1.c cVar = (androidx.lifecycle.u1.c) mVarA.l(LocalViewModelFactoryKt.getLocalOlciViewModelFactory());
                androidx.lifecycle.s sVarC = a6.b.a.c(mVarA, 6);
                if (sVarC == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                mVar3 = mVarA;
                checkInViewModel3 = (CheckInViewModel) a6.d.c(Reflection.getOrCreateKotlinClass(CheckInViewModel.class), sVarC, (String) null, cVar, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
                i6 &= -15;
            } else {
                mVar3 = mVarA;
                checkInViewModel3 = checkInViewModel;
            }
            mVar3.H();
            if (n1.w.P()) {
                n1.w.Y(-238371360, i6, i7, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreen (CheckInScreen.kt:120)");
            }
            Object objL = mVar3.l(AndroidCompositionLocals_androidKt.g());
            Intrinsics.checkNotNull(objL, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity");
            ResortCheckInActivity resortCheckInActivity = (ResortCheckInActivity) objL;
            final DPayProcessBridge dPayProcessBridge = (DPayProcessBridge) mVar3.l(LocalViewModelFactoryKt.getLocalPaymentBridge());
            Object objN = mVar3.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVar3);
                mVar3.G(objN);
            }
            final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN;
            Object objN2 = mVar3.N();
            if (objN2 == aVar.a()) {
                objN2 = new te();
                mVar3.G(objN2);
            }
            final te teVar = (te) objN2;
            n1.m mVar4 = mVar3;
            CreditCardViewModel creditCardViewModel = (CreditCardViewModel) a6.d.c(Reflection.getOrCreateKotlinClass(CreditCardViewModel.class), resortCheckInActivity, (String) null, (androidx.lifecycle.u1.c) mVar3.l(LocalViewModelFactoryKt.getLocalOlciViewModelFactory()), resortCheckInActivity != null ? resortCheckInActivity.getDefaultViewModelCreationExtras() : z5.a.b.c, mVar4, 0, 0);
            final n1.v4 v4VarA = w5.a.a(checkInViewModel3.getCheckInState(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVar4, 0, 7);
            final n1.v4 v4VarA2 = w5.a.a(creditCardViewModel.getCreditCardState(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVar4, 0, 7);
            boolean shouldGoBack = CheckInScreen$lambda$1(v4VarA).getShouldGoBack();
            Unit unit = Unit.INSTANCE;
            boolean zP = mVar4.P(checkInViewModel3) | ((i6 & 112) == 32);
            Object objN3 = mVar4.N();
            if (zP || objN3 == aVar.a()) {
                objN3 = new CheckInScreenKt$CheckInScreen$1$1(checkInViewModel3, checkInArguments, null);
                mVar4.G(objN3);
            }
            n1.z0.g(unit, (Function2) objN3, mVar4, 6);
            boolean zP2 = mVar4.P(checkInViewModel3);
            Object objN4 = mVar4.N();
            if (zP2 || objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p6
                    public final Object invoke(Object obj) {
                        return CheckInScreenKt.CheckInScreen$lambda$4$0(checkInViewModel3, (n1.w0) obj);
                    }
                };
                mVar4.G(objN4);
            }
            n1.z0.c(unit, (Function1) objN4, mVar4, 6);
            OlciAddCreditCardError dPayErrors = CheckInScreen$lambda$2(v4VarA2).getDPayErrors();
            boolean zChanged = mVar4.changed(v4VarA2) | mVar4.P(checkInViewModel3) | mVar4.changed(v4VarA);
            Object objN5 = mVar4.N();
            if (zChanged || objN5 == aVar.a()) {
                objN5 = new CheckInScreenKt$CheckInScreen$3$1(checkInViewModel3, v4VarA2, v4VarA, null);
                mVar4.G(objN5);
            }
            n1.z0.g(dPayErrors, (Function2) objN5, mVar4, 0);
            Boolean boolValueOf = Boolean.valueOf(shouldGoBack);
            boolean zT = ((i7 & 896) == 256) | mVar4.t(shouldGoBack);
            Object objN6 = mVar4.N();
            if (zT || objN6 == aVar.a()) {
                objN6 = new CheckInScreenKt$CheckInScreen$4$1(shouldGoBack, function10, null);
                mVar4.G(objN6);
            }
            n1.z0.g(boolValueOf, (Function2) objN6, mVar4, 0);
            boolean z = (i7 & 112) == 32;
            Object objN7 = mVar4.N();
            if (z || objN7 == aVar.a()) {
                objN7 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q6
                    public final Object invoke() {
                        return CheckInScreenKt.CheckInScreen$lambda$7$0(function9);
                    }
                };
                mVar4.G(objN7);
            }
            d.m.g(true, (Function0) objN7, mVar4, 6, 0);
            final CheckInViewModel checkInViewModel4 = checkInViewModel3;
            jb.f((androidx.compose.ui.e) null, v1.v.e(-1059750756, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r6
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInScreen$lambda$8(v4VarA, function9, function10, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar4, 54), (Function2) null, v1.v.e(-1595664806, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s6
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInScreen$lambda$9(teVar, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar4, 54), (Function2) null, 0, e3.a.a(R.color.vista_tertiary_gradient_bottom, mVar4, 0), 0L, androidx.compose.foundation.layout.x3.d(x3.h.h(0), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), v1.v.e(-427070095, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t6
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInScreenKt.CheckInScreen$lambda$10(function5, function0, function1, function2, function3, function4, function6, function8, function7, checkInViewModel4, v4VarA, v4VarA2, dPayProcessBridge, function11, checkInArguments, p0Var, teVar, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar4, 54), mVar4, 805309488, 181);
            mVar2 = mVar4;
            if (n1.w.P()) {
                n1.w.X();
            }
            checkInViewModel2 = checkInViewModel4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            checkInViewModel2 = checkInViewModel;
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.u6
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CheckInScreen$lambda$11(checkInViewModel2, checkInArguments, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CheckInMainState CheckInScreen$lambda$1(n1.v4<CheckInMainState> v4Var) {
        return (CheckInMainState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreen$lambda$10(Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, final Function1 function7, Function0 function8, final CheckInViewModel checkInViewModel, final n1.v4 v4Var, final n1.v4 v4Var2, final DPayProcessBridge dPayProcessBridge, Function0 function9, final CheckInArguments checkInArguments, kotlinx.coroutines.p0 p0Var, te teVar, androidx.compose.foundation.layout.s2 s2Var, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(s2Var, "paddingValues");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(s2Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-427070095, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreen.<anonymous> (CheckInScreen.kt:207)");
            }
            androidx.compose.ui.e eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.foundation.layout.p2.l(androidx.compose.ui.e.a, s2Var), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarI, aVar.e());
            n1.z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            CheckInMainState checkInMainStateCheckInScreen$lambda$1 = CheckInScreen$lambda$1(v4Var);
            String loaderText = CheckInScreen$lambda$1(v4Var).getLoaderText();
            boolean zChanged = mVar.changed(function7);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.l6
                    public final Object invoke(Object obj) {
                        return CheckInScreenKt.CheckInScreen$lambda$10$0$0$0(function7, (String) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function10 = (Function1) objN;
            boolean zP = mVar.P(checkInViewModel) | mVar.changed(v4Var) | mVar.changed(v4Var2) | mVar.P(dPayProcessBridge);
            Object objN2 = mVar.N();
            if (zP || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.w6
                    public final Object invoke() {
                        return CheckInScreenKt.CheckInScreen$lambda$10$0$1$0(checkInViewModel, dPayProcessBridge, v4Var, v4Var2);
                    }
                };
                mVar.G(objN2);
            }
            Function0 function11 = (Function0) objN2;
            boolean zP2 = mVar.P(checkInViewModel) | mVar.changed(checkInArguments);
            Object objN3 = mVar.N();
            if (zP2 || objN3 == n1.m.a.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h7
                    public final Object invoke() {
                        return CheckInScreenKt.CheckInScreen$lambda$10$0$2$0(checkInViewModel, checkInArguments);
                    }
                };
                mVar.G(objN3);
            }
            CheckInContent(wVar, checkInMainStateCheckInScreen$lambda$1, loaderText, function0, function1, function2, function3, function4, function5, function6, function10, function8, function11, function9, (Function0) objN3, mVar, 6, 0, 0);
            CheckInMainError checkInError = CheckInScreen$lambda$1(v4Var).getCheckInError();
            if (checkInError == null) {
                mVar.s(685239538);
            } else {
                mVar.s(685239539);
                if (checkInError.getType() instanceof CheckInMainErrorType.SubmitCheckInInfoError) {
                    mVar.s(2085661920);
                    boolean zChanged2 = mVar.changed(v4Var) | mVar.changed(checkInError) | mVar.P(checkInViewModel);
                    Object objN4 = mVar.N();
                    if (zChanged2 || objN4 == n1.m.a.a()) {
                        objN4 = new CheckInScreenKt$CheckInScreen$8$1$4$1$1(checkInError, teVar, checkInViewModel, v4Var, null);
                        mVar.G(objN4);
                    }
                    kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, (Function2) objN4, 3, (Object) null);
                    checkInViewModel.dismissError();
                } else {
                    mVar.s(2074443640);
                }
                mVar.q();
            }
            mVar.q();
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreen$lambda$10$0$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreen$lambda$10$0$1$0(CheckInViewModel checkInViewModel, DPayProcessBridge dPayProcessBridge, n1.v4 v4Var, n1.v4 v4Var2) {
        checkInViewModel.saveCheckInData(CheckInScreen$lambda$1(v4Var).getCheckInSource(), CheckInScreen$lambda$2(v4Var2).getDPayErrors(), dPayProcessBridge);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreen$lambda$10$0$2$0(CheckInViewModel checkInViewModel, CheckInArguments checkInArguments) {
        CheckInViewModel.fetchCheckInDataMain$default(checkInViewModel, checkInArguments, true, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreen$lambda$11(CheckInViewModel checkInViewModel, CheckInArguments checkInArguments, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, Function1 function8, Function0 function9, Function0 function10, Function0 function11, int i, int i2, int i3, n1.m mVar, int i4) {
        CheckInScreen(checkInViewModel, checkInArguments, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, mVar, n1.b3.a(i | 1), n1.b3.a(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OlciAddCreditCardState CheckInScreen$lambda$2(n1.v4<OlciAddCreditCardState> v4Var) {
        return (OlciAddCreditCardState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n1.v0 CheckInScreen$lambda$4$0(final CheckInViewModel checkInViewModel, n1.w0 w0Var) {
        Intrinsics.checkNotNullParameter(w0Var, "$this$DisposableEffect");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final androidx.lifecycle.b0 b0Var = new androidx.lifecycle.b0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.b6
            public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                CheckInScreenKt.CheckInScreen$lambda$4$0$0(booleanRef, checkInViewModel, e0Var, aVar);
            }
        };
        final androidx.lifecycle.u lifecycle = androidx.lifecycle.x0.i.a().getLifecycle();
        lifecycle.a(b0Var);
        return new n1.v0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenKt$CheckInScreen$lambda$4$0$$inlined$onDispose$1
            public void dispose() {
                lifecycle.d(b0Var);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CheckInScreen$lambda$4$0$0(Ref.BooleanRef booleanRef, CheckInViewModel checkInViewModel, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        Intrinsics.checkNotNullParameter(e0Var, "<unused var>");
        Intrinsics.checkNotNullParameter(aVar, "event");
        int i = WhenMappings.$EnumSwitchMapping$0[aVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return;
            }
            booleanRef.element = true;
        } else if (booleanRef.element) {
            booleanRef.element = false;
            checkInViewModel.fetchCheckInDataOnStart();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreen$lambda$7$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreen$lambda$8(final n1.v4 v4Var, final Function0 function0, final Function0 function1, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1059750756, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreen.<anonymous> (CheckInScreen.kt:182)");
            }
            String pageTitle = CheckInScreen$lambda$1(v4Var).getPageTitle();
            boolean zChanged = mVar.changed(v4Var) | mVar.changed(function0) | mVar.changed(function1);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.c6
                    public final Object invoke() {
                        return CheckInScreenKt.CheckInScreen$lambda$8$0$0(function0, function1, v4Var);
                    }
                };
                mVar.G(objN);
            }
            CheckInTopBarKt.CheckInTopBar(pageTitle, (Function0) objN, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreen$lambda$8$0$0(Function0 function0, Function0 function1, n1.v4 v4Var) {
        if (CheckInScreen$lambda$1(v4Var).getCheckInError() != null || CheckInScreen$lambda$1(v4Var).isAlreadyCheckedIn() || CheckInScreen$lambda$1(v4Var).isCheckInSuccess()) {
            function1.invoke();
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreen$lambda$9(te teVar, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1595664806, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreen.<anonymous> (CheckInScreen.kt:196)");
            }
            se.f(teVar, (androidx.compose.ui.e) null, ComposableSingletons$CheckInScreenKt.INSTANCE.m341getLambda$386527891$resort_olci_release(), mVar, 390, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    public static final void CreditCardContent(@NotNull String str, @NotNull Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function3, @NotNull String str2, @NotNull Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function4, @Nullable n1.m mVar, final int i) {
        int i2;
        final Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function5;
        final String str3;
        final Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function6;
        final String str4;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function3, "errorMessage");
        Intrinsics.checkNotNullParameter(str2, "subtitle");
        Intrinsics.checkNotNullParameter(function4, "button");
        n1.m mVarA = mVar.A(426740940);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function4) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(426740940, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CreditCardContent (CheckInScreen.kt:614)");
            }
            CheckInCardKt.CardContent(e3.i.b(m2.d.k, R.drawable.icon_credit_card, mVarA, 6), str, str2, function4, function3, mVarA, ((i2 << 3) & 112) | (i2 & 896) | (i2 & 7168) | ((i2 << 9) & 57344), 0);
            str4 = str;
            str3 = str2;
            function5 = function4;
            function6 = function3;
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            function5 = function4;
            str3 = str2;
            function6 = function3;
            str4 = str;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.CreditCardContent$lambda$0(str4, function6, str3, function5, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardContent$lambda$0(String str, Function3 function3, String str2, Function3 function4, int i, n1.m mVar, int i2) {
        CreditCardContent(str, function3, str2, function4, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MessagingCardContent(@NotNull String str, @NotNull String str2, @NotNull Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function3, @Nullable n1.m mVar, final int i) {
        int i2;
        final String str3;
        final String str4;
        final Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function4;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "subtitle");
        Intrinsics.checkNotNullParameter(function3, "button");
        n1.m mVarA = mVar.A(-174551685);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function3) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-174551685, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.MessagingCardContent (CheckInScreen.kt:745)");
            }
            str3 = str;
            str4 = str2;
            function4 = function3;
            CheckInCardKt.CardContent(e3.i.b(m2.d.k, R.drawable.icon_resort_messaging, mVarA, 6), str3, str4, function4, null, mVarA, (i2 << 3) & 8176, 16);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            str3 = str;
            str4 = str2;
            function4 = function3;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.MessagingCardContent$lambda$0(str3, str4, function4, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessagingCardContent$lambda$0(String str, String str2, Function3 function3, int i, n1.m mVar, int i2) {
        MessagingCardContent(str, str2, function3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PetsCardContent(@NotNull String str, @NotNull String str2, @NotNull Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function3, @Nullable n1.m mVar, final int i) {
        int i2;
        final String str3;
        final String str4;
        final Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function4;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "subtitle");
        Intrinsics.checkNotNullParameter(function3, "button");
        n1.m mVarA = mVar.A(1152890183);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function3) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1152890183, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PetsCardContent (CheckInScreen.kt:897)");
            }
            str3 = str;
            str4 = str2;
            function4 = function3;
            CheckInCardKt.CardContent(e3.i.b(m2.d.k, R.drawable.icon_pet_services, mVarA, 6), str3, str4, function4, null, mVarA, (i2 << 3) & 8176, 16);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            str3 = str;
            str4 = str2;
            function4 = function3;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.n6
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.PetsCardContent$lambda$0(str3, str4, function4, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PetsCardContent$lambda$0(String str, String str2, Function3 function3, int i, n1.m mVar, int i2) {
        PetsCardContent(str, str2, function3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PinCardContent(@NotNull String str, @NotNull String str2, @NotNull Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function3, @Nullable n1.m mVar, final int i) {
        int i2;
        final String str3;
        final String str4;
        final Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function4;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "subtitle");
        Intrinsics.checkNotNullParameter(function3, "button");
        n1.m mVarA = mVar.A(-403288500);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function3) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-403288500, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PinCardContent (CheckInScreen.kt:680)");
            }
            str3 = str;
            str4 = str2;
            function4 = function3;
            CheckInCardKt.CardContent(e3.i.b(m2.d.k, R.drawable.icon_pins, mVarA, 6), str3, str4, function4, null, mVarA, (i2 << 3) & 8176, 16);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            str3 = str;
            str4 = str2;
            function4 = function3;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.m7
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.PinCardContent$lambda$0(str3, str4, function4, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PinCardContent$lambda$0(String str, String str2, Function3 function3, int i, n1.m mVar, int i2) {
        PinCardContent(str, str2, function3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RoomRequestsCardContent(@NotNull String str, @NotNull String str2, @NotNull Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function3, @Nullable n1.m mVar, final int i) {
        int i2;
        final String str3;
        final String str4;
        final Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function4;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "subtitle");
        Intrinsics.checkNotNullParameter(function3, "button");
        n1.m mVarA = mVar.A(1096172050);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function3) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1096172050, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.RoomRequestsCardContent (CheckInScreen.kt:883)");
            }
            str3 = str;
            str4 = str2;
            function4 = function3;
            CheckInCardKt.CardContent(e3.i.b(m2.d.k, R.drawable.icon_booking_rooms, mVarA, 6), str3, str4, function4, null, mVarA, (i2 << 3) & 8176, 16);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            str3 = str;
            str4 = str2;
            function4 = function3;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.a6
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.RoomRequestsCardContent$lambda$0(str3, str4, function4, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoomRequestsCardContent$lambda$0(String str, String str2, Function3 function3, int i, n1.m mVar, int i2) {
        RoomRequestsCardContent(str, str2, function3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void StatusHeader(@Nullable final Boolean bool, @Nullable final CardStatusCopies cardStatusCopies, @Nullable n1.m mVar, final int i) {
        int i2;
        String incomplete;
        n1.m mVarA = mVar.A(1314338622);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(bool) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(cardStatusCopies) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1314338622, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.StatusHeader (CheckInScreen.kt:465)");
            }
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                mVarA.s(-1754830030);
                incomplete = cardStatusCopies != null ? cardStatusCopies.getComplete() : null;
                CheckInStatusHeaderKt.CompleteStatusHeader(incomplete != null ? incomplete : "", mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(-1754742610);
                incomplete = cardStatusCopies != null ? cardStatusCopies.getIncomplete() : null;
                CheckInStatusHeaderKt.IncompleteStatusHeader(incomplete != null ? incomplete : "", mVarA, 0);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.v6
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.StatusHeader$lambda$0(bool, cardStatusCopies, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatusHeader$lambda$0(Boolean bool, CardStatusCopies cardStatusCopies, int i, n1.m mVar, int i2) {
        StatusHeader(bool, cardStatusCopies, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void UserCardContent(@NotNull String str, @NotNull String str2, @NotNull Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function3, @Nullable n1.m mVar, final int i) {
        int i2;
        final String str3;
        final String str4;
        final Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function4;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "address");
        Intrinsics.checkNotNullParameter(function3, "button");
        n1.m mVarA = mVar.A(483769118);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function3) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(483769118, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.UserCardContent (CheckInScreen.kt:553)");
            }
            str3 = str;
            str4 = str2;
            function4 = function3;
            CheckInCardKt.CardContent(e3.i.b(m2.d.k, R.drawable.icon_profile, mVarA, 6), str3, str4, function4, null, mVarA, (i2 << 3) & 8176, 16);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            str3 = str;
            str4 = str2;
            function4 = function3;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.e7
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenKt.UserCardContent$lambda$0(str3, str4, function4, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserCardContent$lambda$0(String str, String str2, Function3 function3, int i, n1.m mVar, int i2) {
        UserCardContent(str, str2, function3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
