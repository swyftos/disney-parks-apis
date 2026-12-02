package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AppVersionService;
import jp.tokyodisneyresort.portalapp.domain.apis.ApplicationService;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationCtokenPremierAccessService;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationExperienceShareService;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationLoginService;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.AvatarService;
import jp.tokyodisneyresort.portalapp.domain.apis.ClientAnalyticsService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenAvatarService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenEntryRequestFacilitiesService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenFastPassService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenIfNeedTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenMobileOrderService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenOnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPremierAccessService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPriorityPassService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryPrepareService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryRequestService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryUnprepareService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenStandbyPassAttractionService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenStandbyPassService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.DeviceRegisterService;
import jp.tokyodisneyresort.portalapp.domain.apis.DeviceTokenService;
import jp.tokyodisneyresort.portalapp.domain.apis.ETagFacilityService;
import jp.tokyodisneyresort.portalapp.domain.apis.ETagOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.EtagOnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.ExperienceShareService;
import jp.tokyodisneyresort.portalapp.domain.apis.FacilitiesService;
import jp.tokyodisneyresort.portalapp.domain.apis.FacilityService;
import jp.tokyodisneyresort.portalapp.domain.apis.FutureMultiAssignService;
import jp.tokyodisneyresort.portalapp.domain.apis.GuestsService;
import jp.tokyodisneyresort.portalapp.domain.apis.LastModifiedOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.LoginService;
import jp.tokyodisneyresort.portalapp.domain.apis.MapImageService;
import jp.tokyodisneyresort.portalapp.domain.apis.NewsService;
import jp.tokyodisneyresort.portalapp.domain.apis.OnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.OnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.ParkInfoService;
import jp.tokyodisneyresort.portalapp.domain.apis.PaymentService;
import jp.tokyodisneyresort.portalapp.domain.apis.RadioNodeService;
import jp.tokyodisneyresort.portalapp.domain.apis.ReservationService;
import jp.tokyodisneyresort.portalapp.domain.apis.SimpleService;
import jp.tokyodisneyresort.portalapp.domain.apis.StandbyPassAttractionService;
import jp.tokyodisneyresort.portalapp.domain.apis.TicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.TpsTokenService;
import jp.tokyodisneyresort.portalapp.domain.apis.UrlService;
import jp.tokyodisneyresort.portalapp.domain.apis.UserService;
import jp.tokyodisneyresort.portalapp.domain.apis.VeriTransService;
import jp.tokyodisneyresort.portalapp.domain.apis.VideoDownloadService;
import jp.tokyodisneyresort.portalapp.domain.recommendfoods.RecommendFoodsService;
import jp.tokyodisneyresort.portalapp.domain.recommendgoods.RecommendGoodsService;
import jp.tokyodisneyresort.portalapp.domain.spotlight.SpotlightService;
import kotlin.Metadata;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000Â\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u001b2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020!2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020$2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020'2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020*2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020-2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u0002002\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u0002032\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u0002062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002092\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u00020<2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u00020B2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bC\u0010DJ\u0019\u0010F\u001a\u00020E2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bF\u0010GJ\u0019\u0010I\u001a\u00020H2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020K2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020N2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bO\u0010PJ\u0019\u0010R\u001a\u00020Q2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bR\u0010SJ\u0019\u0010U\u001a\u00020T2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020W2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020Z2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b[\u0010\\J\u0019\u0010^\u001a\u00020]2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b^\u0010_J\u0019\u0010a\u001a\u00020`2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\ba\u0010bJ\u0019\u0010d\u001a\u00020c2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bd\u0010eJ\u0019\u0010g\u001a\u00020f2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bg\u0010hJ\u0019\u0010j\u001a\u00020i2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bj\u0010kJ\u0019\u0010m\u001a\u00020l2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bm\u0010nJ\u0019\u0010p\u001a\u00020o2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bp\u0010qJ\u0017\u0010s\u001a\u00020r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bs\u0010tJ\u0017\u0010v\u001a\u00020u2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bv\u0010wJ\u0019\u0010y\u001a\u00020x2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\by\u0010zJ\u0019\u0010|\u001a\u00020{2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b|\u0010}J\u001a\u0010\u007f\u001a\u00020~2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001d\u0010\u0082\u0001\u001a\u00030\u0081\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001d\u0010\u0085\u0001\u001a\u00030\u0084\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001d\u0010\u0088\u0001\u001a\u00030\u0087\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001d\u0010\u008b\u0001\u001a\u00030\u008a\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001d\u0010\u008e\u0001\u001a\u00030\u008d\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001d\u0010\u0091\u0001\u001a\u00030\u0090\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001d\u0010\u0094\u0001\u001a\u00030\u0093\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001d\u0010\u0097\u0001\u001a\u00030\u0096\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001d\u0010\u009a\u0001\u001a\u00030\u0099\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001d\u0010\u009d\u0001\u001a\u00030\u009c\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001b\u0010 \u0001\u001a\u00030\u009f\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001d\u0010£\u0001\u001a\u00030¢\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001d\u0010¦\u0001\u001a\u00030¥\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b¦\u0001\u0010§\u0001¨\u0006¨\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/a;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "retrofit", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryPrepareService;", "Q", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryPrepareService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryRequestService;", "R", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryRequestService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryUnprepareService;", "S", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryUnprepareService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService;", "w", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/FacilitiesService;", "z", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/FacilitiesService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/GuestsService;", "C", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/GuestsService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/LoginService;", "E", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/LoginService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationLoginService;", "e", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationLoginService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/NewsService;", "H", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/NewsService;", "Ljp/tokyodisneyresort/portalapp/domain/spotlight/SpotlightService;", "U", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/spotlight/SpotlightService;", "Ljp/tokyodisneyresort/portalapp/domain/recommendgoods/RecommendGoodsService;", "O", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/recommendgoods/RecommendGoodsService;", "Ljp/tokyodisneyresort/portalapp/domain/recommendfoods/RecommendFoodsService;", "N", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/recommendfoods/RecommendFoodsService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/PaymentService;", "L", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/PaymentService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/VeriTransService;", "a0", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/VeriTransService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/ReservationService;", "P", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/ReservationService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/MapImageService;", "F", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/MapImageService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/VideoDownloadService;", "b0", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/VideoDownloadService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/FacilityService;", "A", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/FacilityService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/UserService;", "Z", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/UserService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/TicketService;", "W", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/TicketService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenTicketService;", "r", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenTicketService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenIfNeedTicketService;", "l", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenIfNeedTicketService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationTicketService;", "g", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationTicketService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/ParkInfoService;", "K", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/ParkInfoService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/AvatarService;", "h", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/AvatarService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenAvatarService;", "j", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenAvatarService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/AppVersionService;", "a", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/AppVersionService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/UrlService;", "Y", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/UrlService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/TpsTokenService;", "X", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/TpsTokenService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenFastPassService;", "k", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenFastPassService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassService;", "q", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPriorityPassService;", "o", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPriorityPassService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPremierAccessService;", "n", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPremierAccessService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationCtokenPremierAccessService;", "c", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationCtokenPremierAccessService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceTokenService;", "t", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceTokenService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceRegisterService;", "s", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/DeviceRegisterService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;", "i", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/OnlinePhotoService;", "J", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/OnlinePhotoService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;", "m", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/EtagOnlinePhotoService;", "x", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/EtagOnlinePhotoService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/OnlineCheckInService;", "I", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/OnlineCheckInService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationOnlineCheckInService;", "f", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationOnlineCheckInService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/LastModifiedOnlineCheckInService;", "D", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/LastModifiedOnlineCheckInService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/ETagOnlineCheckInService;", "v", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/ETagOnlineCheckInService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/ExperienceShareService;", "y", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/ExperienceShareService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationExperienceShareService;", "d", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationExperienceShareService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/FutureMultiAssignService;", "B", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/FutureMultiAssignService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/SimpleService;", "T", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/SimpleService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/ApplicationService;", "b", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/ApplicationService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenMobileOrderService;", "G", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenMobileOrderService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/RadioNodeService;", "M", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/RadioNodeService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/StandbyPassAttractionService;", "V", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/StandbyPassAttractionService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassAttractionService;", "p", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassAttractionService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/ETagFacilityService;", "u", "(Lretrofit2/Retrofit;)Ljp/tokyodisneyresort/portalapp/domain/apis/ETagFacilityService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1640a {
    public static final C1640a a = new C1640a();

    private C1640a() {
    }

    public final FacilityService A(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(FacilityService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (FacilityService) objCreate;
    }

    public final FutureMultiAssignService B(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(FutureMultiAssignService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (FutureMultiAssignService) objCreate;
    }

    public final GuestsService C(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(GuestsService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (GuestsService) objCreate;
    }

    public final LastModifiedOnlineCheckInService D(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(LastModifiedOnlineCheckInService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (LastModifiedOnlineCheckInService) objCreate;
    }

    public final LoginService E(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(LoginService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (LoginService) objCreate;
    }

    public final MapImageService F(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(MapImageService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (MapImageService) objCreate;
    }

    public final CtokenMobileOrderService G(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenMobileOrderService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenMobileOrderService) objCreate;
    }

    public final NewsService H(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(NewsService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (NewsService) objCreate;
    }

    public final OnlineCheckInService I(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(OnlineCheckInService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (OnlineCheckInService) objCreate;
    }

    public final OnlinePhotoService J(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(OnlinePhotoService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (OnlinePhotoService) objCreate;
    }

    public final ParkInfoService K(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(ParkInfoService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (ParkInfoService) objCreate;
    }

    public final PaymentService L(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(PaymentService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (PaymentService) objCreate;
    }

    public final RadioNodeService M(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(RadioNodeService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (RadioNodeService) objCreate;
    }

    public final RecommendFoodsService N(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(RecommendFoodsService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (RecommendFoodsService) objCreate;
    }

    public final RecommendGoodsService O(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(RecommendGoodsService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (RecommendGoodsService) objCreate;
    }

    public final ReservationService P(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(ReservationService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (ReservationService) objCreate;
    }

    public final CtokenShowEntryPrepareService Q(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenShowEntryPrepareService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenShowEntryPrepareService) objCreate;
    }

    public final CtokenShowEntryRequestService R(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenShowEntryRequestService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenShowEntryRequestService) objCreate;
    }

    public final CtokenShowEntryUnprepareService S(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenShowEntryUnprepareService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenShowEntryUnprepareService) objCreate;
    }

    public final SimpleService T(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(SimpleService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (SimpleService) objCreate;
    }

    public final SpotlightService U(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(SpotlightService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (SpotlightService) objCreate;
    }

    public final StandbyPassAttractionService V(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(StandbyPassAttractionService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (StandbyPassAttractionService) objCreate;
    }

    public final TicketService W(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(TicketService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (TicketService) objCreate;
    }

    public final TpsTokenService X(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(TpsTokenService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (TpsTokenService) objCreate;
    }

    public final UrlService Y(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(UrlService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (UrlService) objCreate;
    }

    public final UserService Z(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(UserService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (UserService) objCreate;
    }

    public final AppVersionService a(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(AppVersionService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (AppVersionService) objCreate;
    }

    public final VeriTransService a0(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(VeriTransService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (VeriTransService) objCreate;
    }

    public final ApplicationService b(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(ApplicationService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (ApplicationService) objCreate;
    }

    public final VideoDownloadService b0(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(VideoDownloadService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (VideoDownloadService) objCreate;
    }

    public final AuthorizationCtokenPremierAccessService c(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(AuthorizationCtokenPremierAccessService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (AuthorizationCtokenPremierAccessService) objCreate;
    }

    public final AuthorizationExperienceShareService d(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(AuthorizationExperienceShareService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (AuthorizationExperienceShareService) objCreate;
    }

    public final AuthorizationLoginService e(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(AuthorizationLoginService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (AuthorizationLoginService) objCreate;
    }

    public final AuthorizationOnlineCheckInService f(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(AuthorizationOnlineCheckInService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (AuthorizationOnlineCheckInService) objCreate;
    }

    public final AuthorizationTicketService g(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(AuthorizationTicketService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (AuthorizationTicketService) objCreate;
    }

    public final AvatarService h(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(AvatarService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (AvatarService) objCreate;
    }

    public final ClientAnalyticsService i(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(ClientAnalyticsService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (ClientAnalyticsService) objCreate;
    }

    public final CtokenAvatarService j(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenAvatarService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenAvatarService) objCreate;
    }

    public final CtokenFastPassService k(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenFastPassService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenFastPassService) objCreate;
    }

    public final CtokenIfNeedTicketService l(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenIfNeedTicketService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenIfNeedTicketService) objCreate;
    }

    public final CtokenOnlinePhotoService m(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenOnlinePhotoService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenOnlinePhotoService) objCreate;
    }

    public final CtokenPremierAccessService n(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenPremierAccessService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenPremierAccessService) objCreate;
    }

    public final CtokenPriorityPassService o(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenPriorityPassService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenPriorityPassService) objCreate;
    }

    public final CtokenStandbyPassAttractionService p(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenStandbyPassAttractionService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenStandbyPassAttractionService) objCreate;
    }

    public final CtokenStandbyPassService q(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenStandbyPassService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenStandbyPassService) objCreate;
    }

    public final CtokenTicketService r(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenTicketService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenTicketService) objCreate;
    }

    public final DeviceRegisterService s(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(DeviceRegisterService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (DeviceRegisterService) objCreate;
    }

    public final DeviceTokenService t(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(DeviceTokenService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (DeviceTokenService) objCreate;
    }

    public final ETagFacilityService u(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(ETagFacilityService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (ETagFacilityService) objCreate;
    }

    public final ETagOnlineCheckInService v(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(ETagOnlineCheckInService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (ETagOnlineCheckInService) objCreate;
    }

    public final CtokenEntryRequestFacilitiesService w(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(CtokenEntryRequestFacilitiesService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (CtokenEntryRequestFacilitiesService) objCreate;
    }

    public final EtagOnlinePhotoService x(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(EtagOnlinePhotoService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (EtagOnlinePhotoService) objCreate;
    }

    public final ExperienceShareService y(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(ExperienceShareService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (ExperienceShareService) objCreate;
    }

    public final FacilitiesService z(Retrofit retrofit) {
        kotlin.jvm.internal.t.f(retrofit, "retrofit");
        Object objCreate = retrofit.create(FacilitiesService.class);
        kotlin.jvm.internal.t.e(objCreate, "create(...)");
        return (FacilitiesService) objCreate;
    }
}
