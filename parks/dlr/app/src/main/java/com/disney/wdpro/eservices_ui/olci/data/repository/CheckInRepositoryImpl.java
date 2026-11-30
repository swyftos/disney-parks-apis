package com.disney.wdpro.eservices_ui.olci.data.repository;

import android.telephony.PhoneNumberUtils;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin.RoomCheckInRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.content.StaticContentRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile.ProfileRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PreArrivalDepartureInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PreArrivalInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInError;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInTravelPlanError;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.SystemError;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.AddressCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeDetailCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeRange;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInAddressCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInAllCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckedInContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CreditCardContainer;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CreditCardCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicyCardCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicyCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsCopiesCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationAddressModalSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortMessagingCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortMessagingCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestCardCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestDetailView;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.domain.AlreadyCheckedInException;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInAddress;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInArrivalTimeData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInCreditCard;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInException;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainScreenCardsCopies;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainScreenCopies;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInOptionals;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInPets;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInPinData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInReservation;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInResortMessagingData;
import com.disney.wdpro.eservices_ui.olci.domain.GeneralErrorException;
import com.disney.wdpro.eservices_ui.olci.domain.NotNetworkConnectionException;
import com.disney.wdpro.eservices_ui.olci.domain.ProfileException;
import com.disney.wdpro.eservices_ui.olci.domain.ReservationCancelledException;
import com.disney.wdpro.eservices_ui.olci.domain.ResortItemException;
import com.disney.wdpro.eservices_ui.olci.domain.RoomCheckTravelPlanException;
import com.disney.wdpro.eservices_ui.olci.domain.StaticContentException;
import com.disney.wdpro.eservices_ui.olci.domain.WrongGuestException;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInRepository;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.ValidateLobbyCheckInUseCase;
import com.disney.wdpro.eservices_ui.olci.utils.StringUtils;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.resort.ResortItem;
import fb.m;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0019\b\u0007\u0018\u0000 t2\u00020\u0001:\u0001tBq\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ:\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0082@¢\u0006\u0004\b%\u0010&J\u001c\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0082@¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J%\u00102\u001a\u0002012\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0#2\u0006\u00100\u001a\u00020(H\u0002¢\u0006\u0004\b2\u00103J'\u00106\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010(2\f\u00105\u001a\b\u0012\u0004\u0012\u0002040#H\u0002¢\u0006\u0004\b6\u00107J-\u0010:\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010(2\b\u00108\u001a\u0004\u0018\u00010\u001e2\b\u00109\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b:\u0010;J=\u0010B\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010(2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010?\u001a\u0004\u0018\u00010>2\u000e\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0#H\u0002¢\u0006\u0004\bB\u0010CJ\u001b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020$H\u0002¢\u0006\u0004\bI\u0010JJ\u0019\u0010L\u001a\u0002012\b\u0010K\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020+H\u0002¢\u0006\u0004\bN\u0010-J\u000f\u0010O\u001a\u00020\u001eH\u0002¢\u0006\u0004\bO\u0010PJ0\u0010W\u001a\b\u0012\u0004\u0012\u00020+0#2\b\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010S\u001a\u00020\u001e2\u0006\u0010T\u001a\u00020+H\u0096@¢\u0006\u0004\bU\u0010VJB\u0010[\u001a\b\u0012\u0004\u0012\u00020$0#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u001e2\u0006\u0010X\u001a\u00020+H\u0096@¢\u0006\u0004\bY\u0010ZJ\u0017\u0010^\u001a\u00020+2\b\u0010]\u001a\u0004\u0018\u00010\\¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020+2\b\u0010]\u001a\u0004\u0018\u00010\\¢\u0006\u0004\b`\u0010_J\u0017\u0010a\u001a\u00020+2\b\u0010]\u001a\u0004\u0018\u00010\\¢\u0006\u0004\ba\u0010_J\u000f\u0010b\u001a\u00020\u001eH\u0016¢\u0006\u0004\bb\u0010PJ\u0016\u0010e\u001a\b\u0012\u0004\u0012\u00020+0#H\u0096@¢\u0006\u0004\bc\u0010dJ\u0010\u0010f\u001a\u00020$H\u0096@¢\u0006\u0004\bf\u0010dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010gR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010hR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010iR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010jR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010kR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010lR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010mR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010nR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010oR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010pR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010qR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010rR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010s¨\u0006u"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/repository/CheckInRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInRepository;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "resortManager", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/checkin/RoomCheckInRemoteDataSource;", "roomCheckInRemoteDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/content/StaticContentRemoteDataSource;", "staticContentRemoteDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/profile/ProfileRemoteDataSource;", "profileRemoteDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "checkInLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;", "staticContentLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;", "profileLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "checkInStaticCopiesLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/ValidateLobbyCheckInUseCase;", "validateLobbyCheckInUseCase", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "executors", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/checkin/RoomCheckInRemoteDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/content/StaticContentRemoteDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/profile/ProfileRemoteDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/ValidateLobbyCheckInUseCase;Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "sourceCheckIn", "localeAsString", "pageKey", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainData;", "fetchRemoteData-yxL6bBk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchRemoteData", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "fetchResortItem", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "hasNetworkConnection", "()Z", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "staticContent", "resortItem", "", "verifyStaticContent", "(Ljava/lang/Object;Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "Lcom/disney/wdpro/service/model/Profile;", "profileResult", "verifyProfileData", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/Object;)V", "notificationEmail", "profile", "saveProfileEmail", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Lcom/disney/wdpro/service/model/Profile;)V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorContent;", "errorContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckedInContent;", "checkedInContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "roomCheckInResult", "verifyRoomCheckInDetails", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorContent;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckedInContent;Ljava/lang/Object;)V", "Lcom/disney/wdpro/httpclient/j0;", "unSuccessStatusException", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInTravelPlanError;", "getServerError", "(Lcom/disney/wdpro/httpclient/j0;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInTravelPlanError;", "getCheckInMainData", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainData;", "roomCheckInDetails", "preloadArrivalTime", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;)V", "shouldShowArrivalTime", "getCheckInSource", "()Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;", "guestCheckInDetails", "checkInSourceProcess", "byPassCardAuth", "saveCheckInData-BWLJW6A", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCheckInData", "refreshData", "getCheckInData-hUnOzRk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCheckInData", "", "exception", "isRoomCheckInGDSError", "(Ljava/lang/Throwable;)Z", "isReservationCheckedIn", "isRoomCheckTravelPlanError", "getNotificationSelections", "isValidSession-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isValidSession", "updateCheckInCards", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/checkin/RoomCheckInRemoteDataSource;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/content/StaticContentRemoteDataSource;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/profile/ProfileRemoteDataSource;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/ValidateLobbyCheckInUseCase;", "Lcom/disney/wdpro/commons/monitor/v;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/repository/CheckInRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,444:1\n1740#2,3:445\n295#2,2:448\n1#3:450\n*S KotlinDebug\n*F\n+ 1 CheckInRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/repository/CheckInRepositoryImpl\n*L\n246#1:445,3\n388#1:448,2\n*E\n"})
public final class CheckInRepositoryImpl implements CheckInRepository {
    public static final int CHECKED_IN_ERROR_CODE = 400100;
    public static final int CHECK_IN_INTERNAL_CODE = 500;
    public static final int CODE_UNCLAIMED_GUESTS = 200;

    @NotNull
    public static final String GDS_SYSTEM = "GDSService";

    @NotNull
    public static final String LOBBY_CHECK_IN = "LobbyCheckIn";

    @NotNull
    public static final String MESSAGE_UNCLAIMED_GUESTS = "unable to locate swid/guid for TransactionalGuest";
    public static final int STATUS_CODE_BAD_REQUEST = 400;
    public static final int STATUS_CODE_FORBIDDEN = 403;
    public static final int STATUS_CODE_NOT_FOUND = 404;

    @NotNull
    public static final String SYSTEM_UNCLAIMED_GUESTS = "SF";

    @NotNull
    public static final String UNDEFINED = "Undefined";

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final CheckInLocalDataSource checkInLocalDataSource;

    @NotNull
    private final CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource;

    @NotNull
    private final Executor executors;

    @NotNull
    private final ProfileLocalDataSource profileLocalDataSource;

    @NotNull
    private final ProfileRemoteDataSource profileRemoteDataSource;

    @NotNull
    private final v reachabilityMonitor;

    @NotNull
    private final ResortManager resortManager;

    @NotNull
    private final RoomCheckInRemoteDataSource roomCheckInRemoteDataSource;

    @NotNull
    private final StaticContentLocalDataSource staticContentLocalDataSource;

    @NotNull
    private final StaticContentRemoteDataSource staticContentRemoteDataSource;

    @NotNull
    private final ValidateLobbyCheckInUseCase validateLobbyCheckInUseCase;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl$fetchResortItem$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl", f = "CheckInRepositoryImpl.kt", i = {0}, l = {177}, m = "fetchResortItem", n = {RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= BluetoothController.ERROR;
            return CheckInRepositoryImpl.this.fetchResortItem(null, this);
        }
    }

    @Inject
    public CheckInRepositoryImpl(@NotNull AccessManager accessManager, @NotNull ResortManager resortManager, @NotNull RoomCheckInRemoteDataSource roomCheckInRemoteDataSource, @NotNull StaticContentRemoteDataSource staticContentRemoteDataSource, @NotNull ProfileRemoteDataSource profileRemoteDataSource, @NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull StaticContentLocalDataSource staticContentLocalDataSource, @NotNull ProfileLocalDataSource profileLocalDataSource, @NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, @NotNull ValidateLobbyCheckInUseCase validateLobbyCheckInUseCase, @NotNull v vVar, @NotNull f fVar, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(resortManager, "resortManager");
        Intrinsics.checkNotNullParameter(roomCheckInRemoteDataSource, "roomCheckInRemoteDataSource");
        Intrinsics.checkNotNullParameter(staticContentRemoteDataSource, "staticContentRemoteDataSource");
        Intrinsics.checkNotNullParameter(profileRemoteDataSource, "profileRemoteDataSource");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(staticContentLocalDataSource, "staticContentLocalDataSource");
        Intrinsics.checkNotNullParameter(profileLocalDataSource, "profileLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        Intrinsics.checkNotNullParameter(validateLobbyCheckInUseCase, "validateLobbyCheckInUseCase");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(executor, "executors");
        this.accessManager = accessManager;
        this.resortManager = resortManager;
        this.roomCheckInRemoteDataSource = roomCheckInRemoteDataSource;
        this.staticContentRemoteDataSource = staticContentRemoteDataSource;
        this.profileRemoteDataSource = profileRemoteDataSource;
        this.checkInLocalDataSource = checkInLocalDataSource;
        this.staticContentLocalDataSource = staticContentLocalDataSource;
        this.profileLocalDataSource = profileLocalDataSource;
        this.checkInStaticCopiesLocalDataSource = checkInStaticCopiesLocalDataSource;
        this.validateLobbyCheckInUseCase = validateLobbyCheckInUseCase;
        this.reachabilityMonitor = vVar;
        this.authenticationManager = fVar;
        this.executors = executor;
        vVar.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0110, code lost:
    
        if (r2 == r8) goto L39;
     */
    /* JADX INFO: renamed from: fetchRemoteData-yxL6bBk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m168fetchRemoteDatayxL6bBk(String str, String str2, String str3, String str4, Continuation<? super Result<CheckInMainData>> continuation) throws CheckInException {
        CheckInRepositoryImpl$fetchRemoteData$1 checkInRepositoryImpl$fetchRemoteData$1;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        ResortItem resortItem;
        String str11;
        String str12;
        Object objMo160fetchProfileIoAF18A;
        if (continuation instanceof CheckInRepositoryImpl$fetchRemoteData$1) {
            checkInRepositoryImpl$fetchRemoteData$1 = (CheckInRepositoryImpl$fetchRemoteData$1) continuation;
            int i = checkInRepositoryImpl$fetchRemoteData$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                checkInRepositoryImpl$fetchRemoteData$1.label = i - BluetoothController.ERROR;
            } else {
                checkInRepositoryImpl$fetchRemoteData$1 = new CheckInRepositoryImpl$fetchRemoteData$1(this, continuation);
            }
        } else {
            checkInRepositoryImpl$fetchRemoteData$1 = new CheckInRepositoryImpl$fetchRemoteData$1(this, continuation);
        }
        CheckInRepositoryImpl$fetchRemoteData$1 checkInRepositoryImpl$fetchRemoteData$2 = checkInRepositoryImpl$fetchRemoteData$1;
        Object obj = checkInRepositoryImpl$fetchRemoteData$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = checkInRepositoryImpl$fetchRemoteData$2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!hasNetworkConnection()) {
                throw new NotNetworkConnectionException();
            }
            checkInRepositoryImpl$fetchRemoteData$2.L$0 = str;
            checkInRepositoryImpl$fetchRemoteData$2.L$1 = str2;
            checkInRepositoryImpl$fetchRemoteData$2.L$2 = str3;
            checkInRepositoryImpl$fetchRemoteData$2.L$3 = str4;
            checkInRepositoryImpl$fetchRemoteData$2.label = 1;
            Object objFetchResortItem = fetchResortItem(str, checkInRepositoryImpl$fetchRemoteData$2);
            if (objFetchResortItem != coroutine_suspended) {
                str5 = str;
                obj = objFetchResortItem;
                str6 = str4;
                str7 = str2;
                str8 = str3;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            String str13 = (String) checkInRepositoryImpl$fetchRemoteData$2.L$3;
            String str14 = (String) checkInRepositoryImpl$fetchRemoteData$2.L$2;
            str7 = (String) checkInRepositoryImpl$fetchRemoteData$2.L$1;
            String str15 = (String) checkInRepositoryImpl$fetchRemoteData$2.L$0;
            ResultKt.throwOnFailure(obj);
            str8 = str14;
            str5 = str15;
            str6 = str13;
        } else if (i2 == 2) {
            resortItem = (ResortItem) checkInRepositoryImpl$fetchRemoteData$2.L$4;
            str12 = (String) checkInRepositoryImpl$fetchRemoteData$2.L$3;
            str10 = (String) checkInRepositoryImpl$fetchRemoteData$2.L$2;
            str9 = (String) checkInRepositoryImpl$fetchRemoteData$2.L$1;
            str11 = (String) checkInRepositoryImpl$fetchRemoteData$2.L$0;
            ResultKt.throwOnFailure(obj);
            ProfileRemoteDataSource profileRemoteDataSource = this.profileRemoteDataSource;
            checkInRepositoryImpl$fetchRemoteData$2.L$0 = SpillingKt.nullOutSpilledVariable(str11);
            checkInRepositoryImpl$fetchRemoteData$2.L$1 = SpillingKt.nullOutSpilledVariable(str9);
            checkInRepositoryImpl$fetchRemoteData$2.L$2 = SpillingKt.nullOutSpilledVariable(str10);
            checkInRepositoryImpl$fetchRemoteData$2.L$3 = SpillingKt.nullOutSpilledVariable(str12);
            checkInRepositoryImpl$fetchRemoteData$2.L$4 = resortItem;
            checkInRepositoryImpl$fetchRemoteData$2.label = 3;
            objMo160fetchProfileIoAF18A = profileRemoteDataSource.mo160fetchProfileIoAF18A(checkInRepositoryImpl$fetchRemoteData$2);
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            resortItem = (ResortItem) checkInRepositoryImpl$fetchRemoteData$2.L$4;
            ResultKt.throwOnFailure(obj);
            objMo160fetchProfileIoAF18A = ((Result) obj).unbox-impl();
        }
        verifyProfileData(resortItem, objMo160fetchProfileIoAF18A);
        Result.Companion companion = Result.Companion;
        return Result.constructor-impl(getCheckInMainData());
        ResortItem resortItem2 = (ResortItem) obj;
        if (resortItem2 == null || resortItem2.getFacilityId() == null) {
            throw new ResortItemException();
        }
        this.checkInLocalDataSource.setResortItem(resortItem2, str6 == null ? "" : str6);
        CheckInRepositoryImpl$fetchRemoteData$2 checkInRepositoryImpl$fetchRemoteData$3 = new CheckInRepositoryImpl$fetchRemoteData$2(this, resortItem2, str5, str7, str8, null);
        checkInRepositoryImpl$fetchRemoteData$2.L$0 = SpillingKt.nullOutSpilledVariable(str5);
        checkInRepositoryImpl$fetchRemoteData$2.L$1 = SpillingKt.nullOutSpilledVariable(str7);
        checkInRepositoryImpl$fetchRemoteData$2.L$2 = SpillingKt.nullOutSpilledVariable(str8);
        checkInRepositoryImpl$fetchRemoteData$2.L$3 = SpillingKt.nullOutSpilledVariable(str6);
        checkInRepositoryImpl$fetchRemoteData$2.L$4 = resortItem2;
        checkInRepositoryImpl$fetchRemoteData$2.label = 2;
        if (q0.g(checkInRepositoryImpl$fetchRemoteData$3, checkInRepositoryImpl$fetchRemoteData$2) != coroutine_suspended) {
            String str16 = str8;
            str9 = str7;
            str10 = str16;
            resortItem = resortItem2;
            str11 = str5;
            str12 = str6;
            ProfileRemoteDataSource profileRemoteDataSource2 = this.profileRemoteDataSource;
            checkInRepositoryImpl$fetchRemoteData$2.L$0 = SpillingKt.nullOutSpilledVariable(str11);
            checkInRepositoryImpl$fetchRemoteData$2.L$1 = SpillingKt.nullOutSpilledVariable(str9);
            checkInRepositoryImpl$fetchRemoteData$2.L$2 = SpillingKt.nullOutSpilledVariable(str10);
            checkInRepositoryImpl$fetchRemoteData$2.L$3 = SpillingKt.nullOutSpilledVariable(str12);
            checkInRepositoryImpl$fetchRemoteData$2.L$4 = resortItem;
            checkInRepositoryImpl$fetchRemoteData$2.label = 3;
            objMo160fetchProfileIoAF18A = profileRemoteDataSource2.mo160fetchProfileIoAF18A(checkInRepositoryImpl$fetchRemoteData$2);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchResortItem(String str, Continuation<? super ResortItem> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                anonymousClass1.label = i - BluetoothController.ERROR;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object reservationWithCoroutines = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(reservationWithCoroutines);
            ResortManager resortManager = this.resortManager;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            reservationWithCoroutines = resortManager.getReservationWithCoroutines(1, str, anonymousClass1);
            if (reservationWithCoroutines == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(reservationWithCoroutines);
        }
        com.disney.wdpro.eservices_ui.commons.utils.Result result = (com.disney.wdpro.eservices_ui.commons.utils.Result) reservationWithCoroutines;
        if (result instanceof com.disney.wdpro.eservices_ui.commons.utils.Result.Success) {
            return ((DisneyResortItem) ((com.disney.wdpro.eservices_ui.commons.utils.Result.Success) result).getData()).getResortItem();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CheckInMainData getCheckInMainData() {
        ArrivalTimeCopies arrivalTime;
        PetPolicyCopies petPolicy;
        RoomRequestCopies roomRequest;
        ResortMessagingCopies resortMessaging;
        PinsCopies pins;
        CreditCardCopies creditCard;
        CheckInAddressCopies address;
        RoomRequestCopies roomRequest2;
        RoomRequestDetailView detailView;
        RoomRequestSection roomRequestSection;
        ReservationAddressModalSection reservationAddressModalSection;
        CheckInStaticCopies checkInStaticCopies = this.checkInStaticCopiesLocalDataSource.getCheckInStaticCopies();
        ArrivalTimeCard card = null;
        CheckInAllCopies strings = checkInStaticCopies != null ? checkInStaticCopies.getStrings() : null;
        CheckInReservation checkInReservationFetchCheckInReservation = this.checkInLocalDataSource.fetchCheckInReservation(strings != null ? strings.getReservationInfo() : null);
        CheckInLocalDataSource checkInLocalDataSource = this.checkInLocalDataSource;
        Address address2 = this.profileLocalDataSource.getAddress();
        CheckInStaticContent checkInStaticContent = this.staticContentLocalDataSource.getCheckInStaticContent();
        CheckInAddress checkInAddressFetchCheckInAddress = checkInLocalDataSource.fetchCheckInAddress(address2, (checkInStaticContent == null || (reservationAddressModalSection = checkInStaticContent.getReservationAddressModalSection()) == null) ? null : reservationAddressModalSection.getTitle());
        CheckInCreditCard checkInCreditCardFetchCheckInCard = this.checkInLocalDataSource.fetchCheckInCard();
        CheckInPinData checkInPinDataFetchCheckInPin = this.checkInLocalDataSource.fetchCheckInPin();
        String selectedArrivalTimeValue = this.checkInLocalDataSource.getSelectedArrivalTimeValue();
        if (selectedArrivalTimeValue == null) {
            selectedArrivalTimeValue = "";
        }
        CheckInArrivalTimeData checkInArrivalTimeData = new CheckInArrivalTimeData(selectedArrivalTimeValue, shouldShowArrivalTime());
        CheckInData checkInData = this.checkInLocalDataSource.getCheckInData();
        String emailNotification = checkInData != null ? checkInData.getEmailNotification() : null;
        if (emailNotification == null) {
            emailNotification = "";
        }
        CheckInData checkInData2 = this.checkInLocalDataSource.getCheckInData();
        String mobileNotification = checkInData2 != null ? checkInData2.getMobileNotification() : null;
        if (mobileNotification == null) {
            mobileNotification = "";
        }
        CheckInResortMessagingData checkInResortMessagingData = new CheckInResortMessagingData(emailNotification, mobileNotification, this.checkInLocalDataSource.getIsNotificationSavedByUser(), this.checkInLocalDataSource.isOlciEdition());
        CheckInPets checkInPetsFetchCheckInPets = this.checkInLocalDataSource.fetchCheckInPets(this.staticContentLocalDataSource.getCheckInStaticContent());
        CheckInLocalDataSource checkInLocalDataSource2 = this.checkInLocalDataSource;
        CheckInStaticContent checkInStaticContent2 = this.staticContentLocalDataSource.getCheckInStaticContent();
        String title = (checkInStaticContent2 == null || (roomRequestSection = checkInStaticContent2.getRoomRequestSection()) == null) ? null : roomRequestSection.getTitle();
        String prioritizeTitle = (strings == null || (roomRequest2 = strings.getRoomRequest()) == null || (detailView = roomRequest2.getDetailView()) == null) ? null : detailView.getPrioritizeTitle();
        CheckInOptionals checkInOptionals = new CheckInOptionals(checkInPetsFetchCheckInPets, checkInLocalDataSource2.fetchCheckInRoomRequest(title, prioritizeTitle != null ? prioritizeTitle : ""));
        CheckInMainScreenCopies checkInMainScreenCopies = new CheckInMainScreenCopies(strings != null ? strings.getCommons() : null, strings != null ? strings.getMainScreen() : null, strings != null ? strings.getErrorScreen() : null, strings != null ? strings.getConfirmationScreen() : null, strings != null ? strings.getAlreadyCheckedInScreen() : null, strings != null ? strings.getReservationInfo() : null, strings != null ? strings.getTermsAndConditions() : null);
        AddressCard card2 = (strings == null || (address = strings.getAddress()) == null) ? null : address.getCard();
        CreditCardContainer card3 = (strings == null || (creditCard = strings.getCreditCard()) == null) ? null : creditCard.getCard();
        PinsCopiesCard card4 = (strings == null || (pins = strings.getPins()) == null) ? null : pins.getCard();
        ResortMessagingCard card5 = (strings == null || (resortMessaging = strings.getResortMessaging()) == null) ? null : resortMessaging.getCard();
        RoomRequestCardCopies card6 = (strings == null || (roomRequest = strings.getRoomRequest()) == null) ? null : roomRequest.getCard();
        PetPolicyCardCopies card7 = (strings == null || (petPolicy = strings.getPetPolicy()) == null) ? null : petPolicy.getCard();
        if (strings != null && (arrivalTime = strings.getArrivalTime()) != null) {
            card = arrivalTime.getCard();
        }
        return new CheckInMainData(checkInReservationFetchCheckInReservation, checkInAddressFetchCheckInAddress, checkInCreditCardFetchCheckInCard, checkInPinDataFetchCheckInPin, checkInResortMessagingData, checkInArrivalTimeData, checkInOptionals, checkInMainScreenCopies, new CheckInMainScreenCardsCopies(card2, card3, card4, card5, card6, card7, card), getCheckInSource(), this.checkInLocalDataSource.getAnalyticsData());
    }

    private final String getCheckInSource() {
        String str = this.checkInLocalDataSource.getLobbyCheckIn() ? "LobbyCheckIn" : null;
        return str == null ? "Undefined" : str;
    }

    private final RoomCheckInTravelPlanError getServerError(j0 unSuccessStatusException) {
        if (unSuccessStatusException != null) {
            return (RoomCheckInTravelPlanError) unSuccessStatusException.getServiceError();
        }
        return null;
    }

    private final boolean hasNetworkConnection() {
        return this.reachabilityMonitor.r() != null && this.reachabilityMonitor.r().b();
    }

    private final void preloadArrivalTime(RoomCheckInDetails roomCheckInDetails) {
        CheckInAllCopies strings;
        ArrivalTimeCopies arrivalTime;
        PreArrivalInfo preArrivalInfo;
        PreArrivalDepartureInfo preArrivalDepartureInfo;
        Object obj = null;
        String arrivalTime2 = (roomCheckInDetails == null || (preArrivalInfo = roomCheckInDetails.getPreArrivalInfo()) == null || (preArrivalDepartureInfo = preArrivalInfo.getPreArrivalDepartureInfo()) == null) ? null : preArrivalDepartureInfo.getArrivalTime();
        if (arrivalTime2 == null || arrivalTime2.length() == 0) {
            return;
        }
        CheckInStaticCopies checkInStaticCopies = this.checkInStaticCopiesLocalDataSource.getCheckInStaticCopies();
        ArrivalTimeDetailCopies detailView = (checkInStaticCopies == null || (strings = checkInStaticCopies.getStrings()) == null || (arrivalTime = strings.getArrivalTime()) == null) ? null : arrivalTime.getDetailView();
        List<ArrivalTimeRange> dvcArrivalTimeRange = detailView != null ? detailView.getDvcArrivalTimeRange() : null;
        if (dvcArrivalTimeRange == null) {
            dvcArrivalTimeRange = CollectionsKt.emptyList();
        }
        List<ArrivalTimeRange> list = dvcArrivalTimeRange;
        List<ArrivalTimeRange> nonDvcArrivalTimeRange = detailView != null ? detailView.getNonDvcArrivalTimeRange() : null;
        if (nonDvcArrivalTimeRange == null) {
            nonDvcArrivalTimeRange = CollectionsKt.emptyList();
        }
        for (Object obj2 : CollectionsKt.plus(list, nonDvcArrivalTimeRange)) {
            if (Intrinsics.areEqual(((ArrivalTimeRange) obj2).getKey(), arrivalTime2)) {
                obj = obj2;
                break;
            }
        }
        ArrivalTimeRange arrivalTimeRange = (ArrivalTimeRange) obj;
        if (arrivalTimeRange != null) {
            CheckInLocalDataSource checkInLocalDataSource = this.checkInLocalDataSource;
            String key = arrivalTimeRange.getKey();
            if (key == null) {
                key = "";
            }
            String value = arrivalTimeRange.getValue();
            checkInLocalDataSource.saveArrivalTime(key, value != null ? value : "");
        }
    }

    private final void saveProfileEmail(ResortItem resortItem, String notificationEmail, Profile profile) {
        if (resortItem == null || resortItem.isOlciFlowCompleted(resortItem.getOlciEligibility())) {
            return;
        }
        if (notificationEmail == null || notificationEmail.length() == 0) {
            CheckInLocalDataSource checkInLocalDataSource = this.checkInLocalDataSource;
            String email = profile != null ? profile.getEmail() : null;
            if (email == null) {
                email = "";
            }
            checkInLocalDataSource.setNotificationEmail(email);
        }
    }

    private final boolean shouldShowArrivalTime() {
        PreArrivalInfo preArrivalInfo;
        RoomCheckInDetails roomCheckInDetails = this.checkInLocalDataSource.getRoomCheckInDetails();
        return ((roomCheckInDetails == null || (preArrivalInfo = roomCheckInDetails.getPreArrivalInfo()) == null) ? false : Intrinsics.areEqual(preArrivalInfo.getShowOlciEta(), Boolean.TRUE)) && !(roomCheckInDetails != null && roomCheckInDetails.isDmeAccommodation());
    }

    private final void verifyProfileData(ResortItem resortItem, Object profileResult) throws CheckInException {
        if (!Result.isSuccess-impl(profileResult)) {
            throw new ProfileException();
        }
        if (Result.isFailure-impl(profileResult)) {
            profileResult = null;
        }
        Profile profile = (Profile) profileResult;
        this.profileLocalDataSource.saveProfile(profile);
        this.profileLocalDataSource.saveAddress(profile != null ? profile.getBillingAddress() : null);
        CheckInData checkInData = this.checkInLocalDataSource.getCheckInData();
        saveProfileEmail(resortItem, checkInData != null ? checkInData.getEmailNotification() : null, profile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void verifyRoomCheckInDetails(ResortItem resortItem, ErrorContent errorContent, CheckedInContent checkedInContent, Object roomCheckInResult) throws CheckInException {
        PreArrivalInfo preArrivalInfo;
        String mobilePhoneNumber;
        PreArrivalInfo preArrivalInfo2;
        String emailAddress = null;
        RoomCheckInDetails roomCheckInDetails = (RoomCheckInDetails) (Result.isFailure-impl(roomCheckInResult) ? null : roomCheckInResult);
        Boolean boolValueOf = Boolean.valueOf(Result.isSuccess-impl(roomCheckInResult));
        Boolean boolValueOf2 = Boolean.valueOf(this.accessManager.currentUserHasOLCIAccess(resortItem));
        Boolean boolValueOf3 = roomCheckInDetails != null ? Boolean.valueOf(roomCheckInDetails.isRoomCheckInDetailsValid()) : null;
        boolean z = false;
        if (roomCheckInDetails != null && !roomCheckInDetails.isReservationCancelled()) {
            z = true;
        }
        List listListOf = CollectionsKt.listOf(new Boolean[]{boolValueOf, boolValueOf2, boolValueOf3, Boolean.valueOf(z)});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                if (!Intrinsics.areEqual((Boolean) it.next(), Boolean.TRUE)) {
                    if (Result.isSuccess-impl(roomCheckInResult) && roomCheckInDetails != null && roomCheckInDetails.isReservationCancelled()) {
                        throw new ReservationCancelledException(errorContent != null ? errorContent.getCancelError() : null);
                    }
                    if (Result.isSuccess-impl(roomCheckInResult) && !this.accessManager.currentUserHasOLCIAccess(resortItem)) {
                        throw new WrongGuestException(errorContent != null ? errorContent.getWrongGuestError() : null);
                    }
                    if (isRoomCheckInGDSError(Result.exceptionOrNull-impl(roomCheckInResult))) {
                        throw new WrongGuestException(errorContent != null ? errorContent.getWrongGuestError() : null);
                    }
                    if (isReservationCheckedIn(Result.exceptionOrNull-impl(roomCheckInResult))) {
                        throw new AlreadyCheckedInException(checkedInContent);
                    }
                    if (isRoomCheckTravelPlanError(Result.exceptionOrNull-impl(roomCheckInResult))) {
                        throw new RoomCheckTravelPlanException();
                    }
                    if (roomCheckInDetails != null && !roomCheckInDetails.isRoomCheckInDetailsValid()) {
                        throw new GeneralErrorException();
                    }
                    throw new GeneralErrorException();
                }
            }
        }
        this.checkInLocalDataSource.setRoomCheckInDetails(roomCheckInDetails);
        this.checkInLocalDataSource.setRoomLocationRequestsOnCheckInData();
        CheckInLocalDataSource checkInLocalDataSource = this.checkInLocalDataSource;
        if (roomCheckInDetails != null && (preArrivalInfo2 = roomCheckInDetails.getPreArrivalInfo()) != null) {
            emailAddress = preArrivalInfo2.getEmailAddress();
        }
        if (emailAddress == null) {
            emailAddress = "";
        }
        checkInLocalDataSource.setNotificationEmail(emailAddress);
        if (roomCheckInDetails != null && (preArrivalInfo = roomCheckInDetails.getPreArrivalInfo()) != null && (mobilePhoneNumber = preArrivalInfo.getMobilePhoneNumber()) != null) {
            this.checkInLocalDataSource.setNotificationMobile(PhoneNumberUtils.formatNumber(mobilePhoneNumber, Locale.US.getCountry()));
        }
        preloadArrivalTime(roomCheckInDetails);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.j0 */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [com.disney.wdpro.eservices_ui.olci.domain.StaticContentException] */
    public final void verifyStaticContent(Object staticContent, ResortItem resortItem) throws j0 {
        i0 i0Var;
        if (Result.isSuccess-impl(staticContent)) {
            StaticContentLocalDataSource staticContentLocalDataSource = this.staticContentLocalDataSource;
            if (Result.isFailure-impl(staticContent)) {
                staticContent = null;
            }
            staticContentLocalDataSource.setCheckInStaticContent((CheckInStaticContent) staticContent);
            return;
        }
        j0 j0Var = Result.exceptionOrNull-impl(staticContent);
        j0 j0Var2 = j0Var instanceof j0 ? j0Var : null;
        int statusCode = j0Var2 != null ? j0Var2.getStatusCode() : CHECK_IN_INTERNAL_CODE;
        String message = j0Var2 != null ? j0Var2.getMessage() : null;
        if (message == null) {
            message = "";
        }
        if (j0Var2 == null || (i0Var = j0Var2.getError()) == null) {
            i0Var = new i0();
        }
        throw new StaticContentException(statusCode, message, i0Var, resortItem);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInRepository
    @Nullable
    /* JADX INFO: renamed from: getCheckInData-hUnOzRk, reason: not valid java name */
    public Object mo169getCheckInDatahUnOzRk(@Nullable String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, boolean z, @NotNull Continuation<? super Result<CheckInMainData>> continuation) {
        CheckInRepositoryImpl$getCheckInData$1 checkInRepositoryImpl$getCheckInData$1;
        if (continuation instanceof CheckInRepositoryImpl$getCheckInData$1) {
            checkInRepositoryImpl$getCheckInData$1 = (CheckInRepositoryImpl$getCheckInData$1) continuation;
            int i = checkInRepositoryImpl$getCheckInData$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                checkInRepositoryImpl$getCheckInData$1.label = i - BluetoothController.ERROR;
            } else {
                checkInRepositoryImpl$getCheckInData$1 = new CheckInRepositoryImpl$getCheckInData$1(this, continuation);
            }
        } else {
            checkInRepositoryImpl$getCheckInData$1 = new CheckInRepositoryImpl$getCheckInData$1(this, continuation);
        }
        CheckInRepositoryImpl$getCheckInData$1 checkInRepositoryImpl$getCheckInData$2 = checkInRepositoryImpl$getCheckInData$1;
        Object objLaunchInNetWorkThread = checkInRepositoryImpl$getCheckInData$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = checkInRepositoryImpl$getCheckInData$2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
            Executor executor = this.executors;
            CheckInRepositoryImpl$getCheckInData$2 checkInRepositoryImpl$getCheckInData$3 = new CheckInRepositoryImpl$getCheckInData$2(this, z, str, str2, str3, str4, null);
            checkInRepositoryImpl$getCheckInData$2.L$0 = SpillingKt.nullOutSpilledVariable(str);
            checkInRepositoryImpl$getCheckInData$2.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            checkInRepositoryImpl$getCheckInData$2.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            checkInRepositoryImpl$getCheckInData$2.L$3 = SpillingKt.nullOutSpilledVariable(str4);
            checkInRepositoryImpl$getCheckInData$2.Z$0 = z;
            checkInRepositoryImpl$getCheckInData$2.label = 1;
            objLaunchInNetWorkThread = executor.launchInNetWorkThread(checkInRepositoryImpl$getCheckInData$3, checkInRepositoryImpl$getCheckInData$2);
            if (objLaunchInNetWorkThread == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
        }
        return ((Result) objLaunchInNetWorkThread).unbox-impl();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInRepository
    @NotNull
    public String getNotificationSelections() {
        CheckInData checkInData = this.checkInLocalDataSource.getCheckInData();
        String mobileNotification = checkInData != null ? checkInData.getMobileNotification() : null;
        CheckInData checkInData2 = this.checkInLocalDataSource.getCheckInData();
        String emailNotification = checkInData2 != null ? checkInData2.getEmailNotification() : null;
        if (emailNotification == null) {
            emailNotification = "";
        }
        if (!m.b(emailNotification)) {
            emailNotification = null;
        }
        if (emailNotification != null) {
            return emailNotification;
        }
        String uSPhoneNumber = mobileNotification != null ? StringUtils.INSTANCE.toUSPhoneNumber(mobileNotification) : null;
        return uSPhoneNumber == null ? "" : uSPhoneNumber;
    }

    public final boolean isReservationCheckedIn(@Nullable Throwable exception) {
        Integer errorCode;
        j0 j0Var = exception instanceof j0 ? (j0) exception : null;
        RoomCheckInTravelPlanError serverError = getServerError(j0Var);
        return (j0Var == null || j0Var.getStatusCode() != 400 || serverError == null || serverError.getErrorCode() == null || (errorCode = serverError.getErrorCode()) == null || errorCode.intValue() != 400100) ? false : true;
    }

    public final boolean isRoomCheckInGDSError(@Nullable Throwable exception) {
        j0 j0Var = exception instanceof j0 ? (j0) exception : null;
        RoomCheckInTravelPlanError serverError = getServerError(j0Var);
        if (j0Var == null || j0Var.getStatusCode() != 403 || serverError == null || serverError.getSystemError() == null) {
            return false;
        }
        SystemError systemError = serverError.getSystemError();
        Intrinsics.checkNotNull(systemError);
        return StringsKt.equals("GDSService", systemError.getSystem(), true);
    }

    public final boolean isRoomCheckTravelPlanError(@Nullable Throwable exception) {
        j0 j0Var = exception instanceof j0 ? (j0) exception : null;
        RoomCheckInTravelPlanError serverError = getServerError(j0Var);
        if (j0Var == null || j0Var.getStatusCode() != 404 || serverError == null || serverError.getRoomCheckInError() == null) {
            return false;
        }
        RoomCheckInError roomCheckInError = serverError.getRoomCheckInError();
        Intrinsics.checkNotNull(roomCheckInError);
        if (roomCheckInError.getSystemError() == null) {
            return false;
        }
        RoomCheckInError roomCheckInError2 = serverError.getRoomCheckInError();
        Intrinsics.checkNotNull(roomCheckInError2);
        SystemError systemError = roomCheckInError2.getSystemError();
        Intrinsics.checkNotNull(systemError);
        if (!StringsKt.equals(MESSAGE_UNCLAIMED_GUESTS, systemError.getMessage(), true)) {
            return false;
        }
        RoomCheckInError roomCheckInError3 = serverError.getRoomCheckInError();
        Intrinsics.checkNotNull(roomCheckInError3);
        SystemError systemError2 = roomCheckInError3.getSystemError();
        Intrinsics.checkNotNull(systemError2);
        if (!StringsKt.equals(SYSTEM_UNCLAIMED_GUESTS, systemError2.getSystem(), true)) {
            return false;
        }
        RoomCheckInError roomCheckInError4 = serverError.getRoomCheckInError();
        Intrinsics.checkNotNull(roomCheckInError4);
        SystemError systemError3 = roomCheckInError4.getSystemError();
        Intrinsics.checkNotNull(systemError3);
        Integer code = systemError3.getCode();
        return code != null && code.intValue() == 200;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInRepository
    @Nullable
    /* JADX INFO: renamed from: isValidSession-IoAF18A, reason: not valid java name */
    public Object mo170isValidSessionIoAF18A(@NotNull Continuation<? super Result<Boolean>> continuation) {
        CheckInRepositoryImpl$isValidSession$1 checkInRepositoryImpl$isValidSession$1;
        if (continuation instanceof CheckInRepositoryImpl$isValidSession$1) {
            checkInRepositoryImpl$isValidSession$1 = (CheckInRepositoryImpl$isValidSession$1) continuation;
            int i = checkInRepositoryImpl$isValidSession$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                checkInRepositoryImpl$isValidSession$1.label = i - BluetoothController.ERROR;
            } else {
                checkInRepositoryImpl$isValidSession$1 = new CheckInRepositoryImpl$isValidSession$1(this, continuation);
            }
        } else {
            checkInRepositoryImpl$isValidSession$1 = new CheckInRepositoryImpl$isValidSession$1(this, continuation);
        }
        Object objLaunchInNetWorkThread = checkInRepositoryImpl$isValidSession$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = checkInRepositoryImpl$isValidSession$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
            Executor executor = this.executors;
            CheckInRepositoryImpl$isValidSession$2 checkInRepositoryImpl$isValidSession$2 = new CheckInRepositoryImpl$isValidSession$2(this, null);
            checkInRepositoryImpl$isValidSession$1.label = 1;
            objLaunchInNetWorkThread = executor.launchInNetWorkThread(checkInRepositoryImpl$isValidSession$2, checkInRepositoryImpl$isValidSession$1);
            if (objLaunchInNetWorkThread == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
        }
        return ((Result) objLaunchInNetWorkThread).unbox-impl();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInRepository
    @Nullable
    /* JADX INFO: renamed from: saveCheckInData-BWLJW6A, reason: not valid java name */
    public Object mo171saveCheckInDataBWLJW6A(@Nullable GuestCheckInDetails guestCheckInDetails, @NotNull String str, boolean z, @NotNull Continuation<? super Result<Boolean>> continuation) {
        CheckInRepositoryImpl$saveCheckInData$1 checkInRepositoryImpl$saveCheckInData$1;
        if (continuation instanceof CheckInRepositoryImpl$saveCheckInData$1) {
            checkInRepositoryImpl$saveCheckInData$1 = (CheckInRepositoryImpl$saveCheckInData$1) continuation;
            int i = checkInRepositoryImpl$saveCheckInData$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                checkInRepositoryImpl$saveCheckInData$1.label = i - BluetoothController.ERROR;
            } else {
                checkInRepositoryImpl$saveCheckInData$1 = new CheckInRepositoryImpl$saveCheckInData$1(this, continuation);
            }
        } else {
            checkInRepositoryImpl$saveCheckInData$1 = new CheckInRepositoryImpl$saveCheckInData$1(this, continuation);
        }
        Object objLaunchInNetWorkThread = checkInRepositoryImpl$saveCheckInData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = checkInRepositoryImpl$saveCheckInData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
            Executor executor = this.executors;
            CheckInRepositoryImpl$saveCheckInData$2 checkInRepositoryImpl$saveCheckInData$2 = new CheckInRepositoryImpl$saveCheckInData$2(this, guestCheckInDetails, str, z, null);
            checkInRepositoryImpl$saveCheckInData$1.L$0 = SpillingKt.nullOutSpilledVariable(guestCheckInDetails);
            checkInRepositoryImpl$saveCheckInData$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            checkInRepositoryImpl$saveCheckInData$1.Z$0 = z;
            checkInRepositoryImpl$saveCheckInData$1.label = 1;
            objLaunchInNetWorkThread = executor.launchInNetWorkThread(checkInRepositoryImpl$saveCheckInData$2, checkInRepositoryImpl$saveCheckInData$1);
            if (objLaunchInNetWorkThread == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
        }
        return ((Result) objLaunchInNetWorkThread).unbox-impl();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInRepository
    @Nullable
    public Object updateCheckInCards(@NotNull Continuation<? super CheckInMainData> continuation) {
        return getCheckInMainData();
    }
}
