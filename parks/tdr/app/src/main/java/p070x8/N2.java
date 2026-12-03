package p070x8;

import A8.I;
import D7.z;
import D8.MyTabContent;
import G7.O;
import G7.g;
import G7.m;
import L8.Y;
import O7.I0;
import O7.J0;
import O7.L0;
import O7.P;
import O7.Q;
import O7.V;
import O7.X;
import O7.r;
import P9.PhotoPendingPurchaseData;
import T7.f;
import U7.B;
import U7.C1911O0;
import U7.C1940p;
import U7.C1946s;
import U7.C1959z;
import U7.e1;
import U7.l;
import U7.o;
import Y8.ShowDialogEvent;
import Y8.ShowSnackbarEvent;
import Y8.ShowToastEvent;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import e8.n;
import f8.i;
import f8.j;
import f8.t;
import h8.k;
import io.realm.W;
import j8.c;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetPhotosResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import n8.e;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.d;
import p066w8.h;
import p079za.G;
import p079za.w;
import p8.q;
import q8.a;
import w7.U;

/* JADX INFO: compiled from: MyTabContentActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b0\u0018\u0000 £\u00012\u00020\u0001:\u0002\u0080\u0001B\u0097\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\f\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\b.\u0010/J!\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J!\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J!\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J#\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\b\u0010<\u001a\u0004\u0018\u00010(¢\u0006\u0004\b=\u0010>J#\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\b\u0010<\u001a\u0004\u0018\u00010(¢\u0006\u0004\b?\u0010>J#\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\b\u0010@\u001a\u0004\u0018\u00010(¢\u0006\u0004\bA\u0010>J!\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u0010<\u001a\u00020(¢\u0006\u0004\bB\u0010>J\u0019\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\bC\u0010/J'\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020D0'¢\u0006\u0004\bF\u0010GJ!\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u0010H\u001a\u000208¢\u0006\u0004\bI\u0010;J!\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u00109\u001a\u000208¢\u0006\u0004\bJ\u0010;J5\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u001a\u0010L\u001a\u0016\u0012\u0004\u0012\u00020(\u0012\n\u0012\b\u0012\u0004\u0012\u0002040'\u0018\u00010K¢\u0006\u0004\bM\u0010NJ!\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u00105\u001a\u000204¢\u0006\u0004\bO\u00107J!\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u0010P\u001a\u000204¢\u0006\u0004\bQ\u00107J#\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\b\u0010R\u001a\u0004\u0018\u000104¢\u0006\u0004\bS\u00107J!\u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u0010T\u001a\u000204¢\u0006\u0004\bU\u00107J=\u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u0010W\u001a\u00020V2\u0006\u00109\u001a\u0002082\b\u0010<\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010X\u001a\u000208¢\u0006\u0004\bY\u0010ZJ\u0019\u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\b[\u0010/J\u0019\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\b\\\u0010/J\u0019\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\b]\u0010/J\u0019\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\b^\u0010/J\u0019\u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\b_\u0010/J\u0019\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\b`\u0010/J\u0019\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\ba\u0010/J\u0019\u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\bb\u0010/J\u0019\u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\bc\u0010/J#\u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\b\u0010<\u001a\u0004\u0018\u00010(¢\u0006\u0004\bd\u0010>J!\u0010f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u0010e\u001a\u000204¢\u0006\u0004\bf\u00107J\u0019\u0010g\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\bg\u0010/J\u0019\u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\bh\u0010/J)\u0010k\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u0010i\u001a\u0002042\u0006\u0010j\u001a\u000204¢\u0006\u0004\bk\u0010lJ!\u0010o\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u0010n\u001a\u00020m¢\u0006\u0004\bo\u0010pJ\u0019\u0010q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\bq\u0010/J\u0019\u0010r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\br\u0010/J\u0019\u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\bs\u0010/J#\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\b\u0010u\u001a\u0004\u0018\u00010t¢\u0006\u0004\bv\u0010wJ3\u0010x\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u00105\u001a\u0002042\u0006\u0010W\u001a\u00020V2\b\u0010@\u001a\u0004\u0018\u00010(¢\u0006\u0004\bx\u0010yJ3\u0010z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u00105\u001a\u0002042\u0006\u0010W\u001a\u00020V2\b\u0010@\u001a\u0004\u0018\u00010(¢\u0006\u0004\bz\u0010yJ)\u0010{\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u00105\u001a\u0002042\u0006\u0010W\u001a\u00020V¢\u0006\u0004\b{\u0010|J\u0019\u0010}\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\b}\u0010/J!\u0010~\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+2\u0006\u0010R\u001a\u000204¢\u0006\u0004\b~\u00107J\u0019\u0010\u007f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0+¢\u0006\u0004\b\u007f\u0010/R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0016\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0016\u0010\u001a\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u008b\u0001R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0016\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0016\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001¨\u0006¤\u0001"}, d2 = {"Lx8/N2;", "", "Lp8/q;", "ticketLogic", "Ln8/e;", "reservationLogic", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "LT7/f;", "facilityLogic", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "onlinePhotoLogic", "Le8/n;", "onlineCheckInLogic", "Lc8/e;", "myPlanLogic", "Lq8/a;", "ticketAndHistoryLogic", "LS7/b;", "experienceShareLogic", "Lo8/b;", "spotlightLogic", "Lt8/f;", "userInformationLogic", "photoLogic", "Lf8/j;", "photoBillingLogic", "Lb8/f;", "mobileOrderLogic", "Lj8/c;", "radioNodeLogic", "LM7/b;", "clientGeneralLogLogic", "Lw7/U;", "gaTracker", "<init>", "(Lp8/q;Ln8/e;LU7/l;Lh8/k;LT7/f;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Le8/n;Lc8/e;Lq8/a;LS7/b;Lo8/b;Lt8/f;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Lf8/j;Lb8/f;Lj8/c;LM7/b;Lw7/U;)V", "", "Ljava/util/Date;", "O0", "()Ljava/util/List;", "Lkotlin/Function0;", "Lw8/h;", "LD8/A;", "Z0", "()LKa/a;", "", "itemPosition", "V", "(I)LKa/a;", "", "receiptNo", "A0", "(Ljava/lang/String;)LKa/a;", "", "isLoggedIn", "o1", "(Z)LKa/a;", "date", "X0", "(Ljava/util/Date;)LKa/a;", "M0", "selectedDate", "m1", "T0", "P0", "Lta/l;", "ticketDeleteTypes", "d1", "(Ljava/util/List;)LKa/a;", "isNeededTicketDeleteNotice", "X", "H1", "Lza/q;", "registeredTicketInfo", "F1", "(Lza/q;)LKa/a;", "x1", "orderId", "v1", "entitlementId", "B1", "winningEntryRequestGroupId", "z1", "Landroid/content/Context;", "context", "fromTvc2", "f1", "(Landroid/content/Context;ZLjava/util/Date;Z)LKa/a;", "Z", "K0", "R0", "D1", "h0", "j0", "w0", "C0", "u0", "E0", "invitationCode", "b1", "b0", "V0", "purchaseToken", "product", "k1", "(Ljava/lang/String;Ljava/lang/String;)LKa/a;", "LP9/i;", "photoPendingPurchaseData", "i1", "(LP9/i;)LKa/a;", "d0", "f0", "s0", "Landroid/os/Bundle;", "tvc2Data", "y0", "(Landroid/os/Bundle;)LKa/a;", "p0", "(Ljava/lang/String;Landroid/content/Context;Ljava/util/Date;)LKa/a;", "l0", "n0", "(Ljava/lang/String;Landroid/content/Context;)LKa/a;", "I0", "G0", "t1", "a", "Lp8/q;", "b", "Ln8/e;", "c", "LU7/l;", "d", "Lh8/k;", "e", "LT7/f;", "f", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "g", "Le8/n;", "h", "Lc8/e;", "i", "Lq8/a;", "j", "LS7/b;", "k", "Lo8/b;", "l", "Lt8/f;", "m", "n", "Lf8/j;", "o", "Lb8/f;", "p", "Lj8/c;", "q", "LM7/b;", "r", "Lw7/U;", "s", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class N2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final q ticketLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final e reservationLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final k premierAccessLogic;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final OnlinePhotoLogic onlinePhotoLogic;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final n onlineCheckInLogic;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final c8.e myPlanLogic;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final a ticketAndHistoryLogic;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final S7.b experienceShareLogic;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final o8.b spotlightLogic;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final t8.f userInformationLogic;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final OnlinePhotoLogic photoLogic;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final j photoBillingLogic;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final b8.f mobileOrderLogic;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final c radioNodeLogic;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final M7.b clientGeneralLogLogic;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final U gaTracker;

    /* JADX INFO: compiled from: MyTabContentActionCreator.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[J0.values().length];
            try {
                iArr[J0.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public N2(q ticketLogic, e reservationLogic, l fastPassLogic, k premierAccessLogic, f facilityLogic, OnlinePhotoLogic onlinePhotoLogic, n onlineCheckInLogic, c8.e myPlanLogic, a ticketAndHistoryLogic, S7.b experienceShareLogic, o8.b spotlightLogic, t8.f userInformationLogic, OnlinePhotoLogic photoLogic, j photoBillingLogic, b8.f mobileOrderLogic, c radioNodeLogic, M7.b clientGeneralLogLogic, U gaTracker) {
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(reservationLogic, "reservationLogic");
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(premierAccessLogic, "premierAccessLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(onlinePhotoLogic, "onlinePhotoLogic");
        C1346t.f(onlineCheckInLogic, "onlineCheckInLogic");
        C1346t.f(myPlanLogic, "myPlanLogic");
        C1346t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C1346t.f(experienceShareLogic, "experienceShareLogic");
        C1346t.f(spotlightLogic, "spotlightLogic");
        C1346t.f(userInformationLogic, "userInformationLogic");
        C1346t.f(photoLogic, "photoLogic");
        C1346t.f(photoBillingLogic, "photoBillingLogic");
        C1346t.f(mobileOrderLogic, "mobileOrderLogic");
        C1346t.f(radioNodeLogic, "radioNodeLogic");
        C1346t.f(clientGeneralLogLogic, "clientGeneralLogLogic");
        C1346t.f(gaTracker, "gaTracker");
        this.ticketLogic = ticketLogic;
        this.reservationLogic = reservationLogic;
        this.fastPassLogic = fastPassLogic;
        this.premierAccessLogic = premierAccessLogic;
        this.facilityLogic = facilityLogic;
        this.onlinePhotoLogic = onlinePhotoLogic;
        this.onlineCheckInLogic = onlineCheckInLogic;
        this.myPlanLogic = myPlanLogic;
        this.ticketAndHistoryLogic = ticketAndHistoryLogic;
        this.experienceShareLogic = experienceShareLogic;
        this.spotlightLogic = spotlightLogic;
        this.userInformationLogic = userInformationLogic;
        this.photoLogic = photoLogic;
        this.photoBillingLogic = photoBillingLogic;
        this.mobileOrderLogic = mobileOrderLogic;
        this.radioNodeLogic = radioNodeLogic;
        this.clientGeneralLogLogic = clientGeneralLogLogic;
        this.gaTracker = gaTracker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h A1(N2 n2, String str) {
        List listR = n2.ticketLogic.R();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR) {
            if (C1346t.a(((R7.h) obj).e(), str)) {
                arrayList.add(obj);
            }
        }
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, arrayList, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741311, null), I.UPDATE_NEW_RESERVATIONS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h B0(N2 n2, String str) {
        List listO = n2.reservationLogic.o(str);
        boolean z = listO != null ? !listO.isEmpty() : false;
        n2.reservationLogic.x(n2.reservationLogic.w());
        List listV = n2.ticketLogic.V(n2.reservationLogic.v());
        if (!listV.isEmpty()) {
            U.H1(n2.gaTracker, I0.b, (p058ta.f) null, 2, (Object) null);
            for (TicketInfoV7 ticketInfoV7 : n2.ticketLogic.k0(new D7.j(listV, (List) null, 2, (C1338k) null)).a()) {
                Date dateZn = ticketInfoV7.zn();
                if (dateZn == null) {
                    dateZn = new Date(0L);
                }
                n2.ticketLogic.U(dateZn, !e1.r(ticketInfoV7), I0.b, true, ticketInfoV7);
            }
        }
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, z, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073739775, null), I.CHECK_SAME_RESERVATION_EXIST);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h C1(String str, N2 n2) {
        o oVarA;
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            FastPassStandardV2 fastPassStandardV2S = n2.fastPassLogic.s(C1321q.e(str));
            if (fastPassStandardV2S != null) {
                f fVar = n2.facilityLogic;
                FastPassAvailableFacility fastPassAvailableFacilityZm = fastPassStandardV2S.Zm();
                U7.c cVarA = B.a(fastPassStandardV2S, fVar.v(fastPassAvailableFacilityZm != null ? fastPassAvailableFacilityZm.a4() : null));
                if (cVarA != null) {
                    arrayList.add(cVarA);
                }
            }
            FastPassNonStandardV3 fastPassNonStandardV3P = n2.fastPassLogic.p(C1321q.e(str));
            if (fastPassNonStandardV3P != null && (oVarA = C1959z.A(fastPassNonStandardV3P, n2.facilityLogic)) != null) {
                arrayList.add(oVarA);
            }
            PremierAccessContentV3 premierAccessContentV3G = n2.premierAccessLogic.g(C1321q.e(str));
            if (premierAccessContentV3G != null) {
                h8.f.a aVar = h8.f.Q;
                f fVar2 = n2.facilityLogic;
                PremierAccessAvailableFacility premierAccessAvailableFacilityAn = premierAccessContentV3G.an();
                h8.f fVarB = h8.f.a.b(aVar, premierAccessContentV3G, fVar2.v(premierAccessAvailableFacilityAn != null ? premierAccessAvailableFacilityAn.a4() : null), (Entertainment) null, 4, (Object) null);
                if (fVarB != null) {
                    arrayList.add(fVarB);
                }
            }
        }
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, arrayList, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741311, null), I.UPDATE_NEW_RESERVATIONS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h D0(N2 n2) {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, n2.ticketAndHistoryLogic.a(), null, null, null, null, null, null, null, false, null, 1072693247, null), I.UPDATE_EXPERIENCE_ALL_TICKET_ENTRY_HISTORIES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h E1(N2 n2) {
        d error;
        try {
            n2.onlinePhotoLogic.G(n2.onlinePhotoLogic.x());
            error = d.c.a;
        } catch (Exception e) {
            error = n2.onlinePhotoLogic.l() != null ? d.c.a : new d.ERROR(e);
        }
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, error, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073676287, null), I.UPDATE_PHOTO_KEY_REQUEST_RESULT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h F0(Date date, N2 n2) {
        return date != null ? new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, n2.experienceShareLogic.d(date), null, null, null, null, false, null, 1065353215, null), I.UPDATE_EXPERIENCE_SHARE_GROUP) : new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h G1(p079za.q qVar, N2 n2) {
        MyTabContent myTabContent = new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null);
        if (qVar != null) {
            Date date = (Date) qVar.a();
            List listO = n2.ticketLogic.O((List) qVar.b());
            ArrayList arrayList = new ArrayList();
            Iterator it = listO.iterator();
            while (it.hasNext()) {
                TicketInfoV7 ticketInfoV7Bn = ((TicketGroupTicketV3) it.next()).bn();
                if (ticketInfoV7Bn != null) {
                    arrayList.add(ticketInfoV7Bn);
                }
            }
            myTabContent.T(w.a(date, arrayList));
        }
        return new h(myTabContent, I.UPDATE_REGISTERED_TICKET_INFO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h H0(N2 n2, String str) {
        o oVarA;
        FastPassNonStandardV3 fastPassNonStandardV3P = n2.fastPassLogic.p(C1321q.e(str));
        if (fastPassNonStandardV3P != null) {
            W wZm = fastPassNonStandardV3P.Zm();
            ArrayList arrayList = new ArrayList(C1321q.v(wZm, 10));
            Iterator it = wZm.iterator();
            while (it.hasNext()) {
                arrayList.add(((RealmString) it.next()).Zm());
            }
            oVarA = o.F.a(fastPassNonStandardV3P, n2.facilityLogic.k(arrayList));
        } else {
            oVarA = null;
        }
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, oVarA, 536870911, null), I.GET_FAST_PASS_NONSTANDARD_INFO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h I1(N2 n2, boolean z) {
        List listL = n2.ticketLogic.L();
        ArrayList arrayList = new ArrayList();
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            C1321q.B(arrayList, e1.m((TicketGroupV3) it.next()));
        }
        List listB0 = C1321q.b0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listL.iterator();
        while (it2.hasNext()) {
            C1321q.B(arrayList2, e1.l((TicketGroupV3) it2.next()));
        }
        List listB1 = C1321q.b0(arrayList2);
        n2.ticketLogic.t0(listL, z);
        return new h(new MyTabContent(null, null, null, null, null, listB1, listB0, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741727, null), I.UPDATE_TICKET_DELETE_TYPES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h J0(N2 n2) {
        RadioNodeTokenRealmObject radioNodeTokenRealmObjectD = n2.radioNodeLogic.d();
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, radioNodeTokenRealmObjectD != null ? radioNodeTokenRealmObjectD.cn() : false, null, 805306367, null), I.GET_RADIO_NODE_OPT_IN_PREFERENCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    public static final h L0(N2 n2) {
        String strKn;
        W wAn;
        PhotoImageV2 photoImageV2;
        PhotoGetPhotosResponseV2 photoGetPhotosResponseV2M = n2.onlinePhotoLogic.m();
        if (photoGetPhotosResponseV2M == null || (wAn = photoGetPhotosResponseV2M.an()) == null) {
            strKn = "";
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : wAn) {
                if (((PhotoImageV2) obj).on() == null) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList == null || (photoImageV2 = (PhotoImageV2) C1321q.L0(arrayList, Na.d.INSTANCE)) == null || (strKn = photoImageV2.kn()) == null) {
                strKn = "";
            }
        }
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, strKn, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073725439, null), I.UPDATE_PHOTO_URL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h N0(Date date, N2 n2) {
        return date != null ? new h(new MyTabContent(null, n2.myPlanLogic.f(date), null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741821, null), I.UPDATE_RESERVATION_LIST) : new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
    }

    private final List<Date> O0() {
        ArrayList arrayList = new ArrayList();
        C1321q.B(arrayList, q.N(this.ticketLogic, false, 1, (Object) null));
        C1321q.B(arrayList, this.ticketLogic.Q());
        C1321q.B(arrayList, this.reservationLogic.m());
        C1321q.B(arrayList, this.onlineCheckInLogic.O());
        C1321q.B(arrayList, this.fastPassLogic.v());
        C1321q.B(arrayList, this.experienceShareLogic.f());
        C1321q.B(arrayList, this.mobileOrderLogic.k());
        ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(C1940p.j((Date) it.next()));
        }
        return C1321q.S0(C1321q.b0(arrayList2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h Q0(N2 n2) {
        v7.f.a.E1(n2.ticketLogic.P());
        return new h(new MyTabContent(null, null, null, null, n2.O0(), null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741807, null), I.UPDATE_SELECTABLE_USE_DATE_LIST);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h S0(N2 n2) {
        Boolean boolZm;
        PhotoNewImageResponse photoNewImageResponseN = n2.onlinePhotoLogic.n();
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, (photoNewImageResponseN == null || (boolZm = photoNewImageResponseN.Zm()) == null) ? false : boolZm.booleanValue(), null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073709055, null), I.UPDATE_SHOW_PHOTO_NEW_BADGE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h U0(N2 n2, Date date) {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, n2.reservationLogic.s(date), null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073733631, null), I.UPDATE_SMART_KEY_LIST);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h W(int i) {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, i, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073740799, null), I.UPDATE_RESERVATION_ADD_POSITION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h W0(N2 n2) {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, n2.spotlightLogic.b(), null, null, false, null, 1040187391, null), I.UPDATE_SPOTLIGHT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h Y(boolean z) {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, z, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073737727, null), I.CHANGE_TICKET_DELETE_NOTICE_FLAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h Y0(N2 n2, Date date) {
        v7.f.a.E1(n2.ticketLogic.P());
        if (date == null) {
            return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
        }
        TicketGroupV3 ticketGroupV3K = n2.ticketLogic.K(date);
        return new h(new MyTabContent(null, null, (ticketGroupV3K == null || !e1.i(ticketGroupV3K)) ? null : ticketGroupV3K, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741819, null), I.UPDATE_TICKET_GROUP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h a0() {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.CLEAR_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h a1(N2 n2) {
        MyTabContent myTabContent = new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null);
        myTabContent.f0(null);
        myTabContent.X(C1321q.k());
        myTabContent.Y(C1321q.k());
        myTabContent.d0(C1321q.k());
        myTabContent.b0(C1321q.k());
        myTabContent.H(null);
        myTabContent.c0(n2.spotlightLogic.b());
        return new h(myTabContent, I.INITIALIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h c0() {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.CLEAR_EXPERIENCE_SHARE_INVITED_GROUP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h c1(String str, N2 n2) {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, n2.experienceShareLogic.k(O7.b.b, new D7.l(str)).Zm(), null, null, null, false, null, 1056964607, null), I.UPDATE_EXPERIENCE_SHARE_INVITED_GROUP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h e0() {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.PHOTO_PENDING_PURCHASE_CLEARED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h e1(List list) {
        return new h(new MyTabContent(null, null, null, null, null, list, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741791, null), I.UPDATE_TICKET_DELETE_TYPES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h g0() {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.CHECKOUT_REQUESTED_TOKEN_CLEARED);
    }

    public static /* synthetic */ Ka.a g1(N2 n2, Context context, boolean z, Date date, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = false;
        }
        return n2.f1(context, z, date, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h h1(boolean z, N2 n2, Date date, boolean z2, Context context) {
        MyTabContent myTabContent = new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null);
        if (z) {
            ReservationHistoriesResponseV2 reservationHistoriesResponseV2W = n2.reservationLogic.w();
            n2.reservationLogic.x(reservationHistoriesResponseV2W);
            n2.onlineCheckInLogic.y();
            n2.onlineCheckInLogic.i0(reservationHistoriesResponseV2W);
            m mVarE0 = n2.onlineCheckInLogic.e0();
            if (mVarE0 != null) {
                List listM = n2.onlineCheckInLogic.M();
                n2.onlineCheckInLogic.A(context);
                n2.onlineCheckInLogic.k0(context, mVarE0);
                myTabContent.N(n2.onlineCheckInLogic.H(listM, n2.onlineCheckInLogic.M()));
            }
            if (!n2.ticketLogic.V(n2.reservationLogic.v()).isEmpty()) {
                U.H1(n2.gaTracker, I0.b, (p058ta.f) null, 2, (Object) null);
            }
            myTabContent.b0(n2.reservationLogic.s(date));
            n2.fastPassLogic.O(n2.fastPassLogic.z());
            PhotoNewImageResponse photoNewImageResponseD = n2.onlinePhotoLogic.D();
            n2.onlinePhotoLogic.M(photoNewImageResponseD);
            Boolean boolZm = photoNewImageResponseD.Zm();
            myTabContent.a0(boolZm != null ? boolZm.booleanValue() : false);
            n2.experienceShareLogic.b(n2.experienceShareLogic.n());
            n2.mobileOrderLogic.q(n2.mobileOrderLogic.n());
        }
        n2.o1(z).invoke();
        Log.d("refresh", "refresh");
        if (z2) {
            List listL = n2.ticketLogic.L();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listL) {
                W wAn = ((TicketGroupV3) obj).an();
                if (wAn == null || !wAn.isEmpty()) {
                    Iterator it = wAn.iterator();
                    while (it.hasNext()) {
                        TicketInfoV7 ticketInfoV7Bn = ((TicketGroupTicketV3) it.next()).bn();
                        if ((ticketInfoV7Bn != null ? ticketInfoV7Bn.ln() : null) == J0.c) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
            n2.ticketLogic.t0(arrayList, z);
        } else {
            myTabContent.d0(((MyTabContent) ((p7.a) n2.H1(z).invoke()).b).w());
        }
        if (date != null) {
            myTabContent.f0(n2.ticketLogic.K(date));
        }
        myTabContent.Y(((MyTabContent) ((p7.a) n2.P0().invoke()).b).s());
        myTabContent.c0(n2.spotlightLogic.b());
        return new h(myTabContent, I.REFRESH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h i0() {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, d.b.a, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073676287, null), I.UPDATE_PHOTO_KEY_REQUEST_RESULT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
    public static final h j1(N2 n2, PhotoPendingPurchaseData photoPendingPurchaseData) throws ServerErrorException {
        O7.c cVar;
        P p;
        String strC;
        String strL;
        Date date;
        String strB;
        r rVarF;
        O7.W wA;
        String strA;
        String strB2;
        String strA2;
        String strD;
        String strJ;
        String strH;
        String strE;
        String strL2;
        W wI;
        Object next;
        W wA2;
        Object next2;
        O o = (O) n2.userInformationLogic.l().requestUserProfile().execute().body();
        if (o == null) {
            throw new ServerErrorException();
        }
        n2.userInformationLogic.p(o);
        L0 l0A = o.a();
        if (l0A == null || (wA2 = l0A.a()) == null) {
            cVar = null;
        } else {
            Iterator it = wA2.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (((O7.c) next2).e() != O7.d.c);
            cVar = (O7.c) next2;
        }
        L0 l0A2 = o.a();
        if (l0A2 == null || (wI = l0A2.i()) == null) {
            p = null;
        } else {
            Iterator it2 = wI.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((P) next).b() != Q.e);
            p = (P) next;
        }
        L0 l0A3 = o.a();
        String str = (l0A3 == null || (strL2 = l0A3.l()) == null) ? "" : strL2;
        L0 l0A4 = o.a();
        String str2 = (l0A4 == null || (strE = l0A4.e()) == null) ? "" : strE;
        L0 l0A5 = o.a();
        String str3 = (l0A5 == null || (strH = l0A5.h()) == null) ? "" : strH;
        L0 l0A6 = o.a();
        String str4 = (l0A6 == null || (strJ = l0A6.j()) == null) ? "" : strJ;
        L0 l0A7 = o.a();
        String strG = l0A7 != null ? l0A7.g() : null;
        L0 l0A8 = o.a();
        Date dateC = l0A8 != null ? l0A8.c() : null;
        if (cVar == null || (strC = cVar.c()) == null) {
            strC = "";
        }
        t tVar = new t(strC);
        String str5 = (cVar == null || (strD = cVar.d()) == null) ? "" : strD;
        String str6 = (cVar == null || (strA2 = cVar.a()) == null) ? "" : strA2;
        String str7 = (cVar == null || (strB2 = cVar.b()) == null) ? "" : strB2;
        String str8 = (p == null || (strA = p.a()) == null) ? "" : strA;
        L0 l0A9 = o.a();
        i iVar = new i(str, str2, str3, str4, strG, dateC, tVar, str5, str6, str7, str8, l0A9 != null ? l0A9.d() : null);
        L0 l0A10 = o.a();
        if (l0A10 == null || (strL = l0A10.l()) == null) {
            strL = "";
        }
        L0 l0A11 = o.a();
        if (l0A11 == null || (date = l0A11.c()) == null) {
            date = new Date(0L);
        }
        L0 l0A12 = o.a();
        if (l0A12 == null || (rVarF = l0A12.f()) == null || (wA = U7.r.a(rVarF)) == null || (strB = wA.b()) == null) {
            strB = "";
        }
        n2.photoLogic.s(photoPendingPurchaseData.getOrderUniqueId(), new z(new V(strL, date, strB), iVar.w(O7.U.c), (PhotoShippingAddress) null, (String) null, (String) null, (String) null, (String) null, new X(photoPendingPurchaseData.getPurchaseToken(), photoPendingPurchaseData.getProductId()), 124, (C1338k) null));
        n2.clientGeneralLogLogic.b(M7.b.a.a, "Order Confirmation: my tab deferred payment");
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, photoPendingPurchaseData.getPurchaseToken(), false, null, 939524095, null), I.CHECKOUT_REQUESTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h k0() {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.CLEAR_TICKET_SPECIFIC_CATEGORIES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h l1(N2 n2, String str, String str2) {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, new PhotoPendingPurchaseData(n2.photoBillingLogic.a(str), str, str2), null, false, null, 1006632959, null), I.PHOTO_PENDING_PURCHASE_REQUESTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h m0(N2 n2, String str, Context context, Date date) {
        n2.reservationLogic.x(n2.reservationLogic.w());
        TicketReservationV2 ticketReservationV2F = n2.reservationLogic.f(str);
        Y.Companion companion = Y.INSTANCE;
        String string = context.getString(R.string.label_tvc_reservation_canceled);
        C1346t.e(string, "getString(...)");
        Y yD = companion.d(string);
        if (!(ticketReservationV2F instanceof TicketReservationV2)) {
            if (ticketReservationV2F != null) {
                X8.a.a.b(new ShowDialogEvent(yD, "OlcBlurDialogFragment"));
                return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
            }
            h<MyTabContent> hVarInvoke = n2.f1(context, true, date, true).invoke();
            X8.a.a.b(new ShowDialogEvent(yD, "OlcBlurDialogFragment"));
            return hVarInvoke;
        }
        g gVarK0 = n2.ticketLogic.k0(new D7.j(C1321q.e(ticketReservationV2F.bn()), (List) null, 2, (C1338k) null));
        if (gVarK0.a().isEmpty()) {
            X8.a.a.b(new ShowDialogEvent(yD, "OlcBlurDialogFragment"));
            return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
        }
        TicketInfoV7 ticketInfoV7 = (TicketInfoV7) C1321q.l0(gVarK0.a());
        J0 j0Ln = ticketInfoV7 != null ? ticketInfoV7.ln() : null;
        if ((j0Ln == null ? -1 : b.a[j0Ln.ordinal()]) != 1) {
            X8.a.a.b(new ShowDialogEvent(yD, "OlcBlurDialogFragment"));
            return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
        }
        h<MyTabContent> hVarInvoke2 = n2.f1(context, true, date, true).invoke();
        new ShowSnackbarEvent(p058ta.l.VOIDED.j(context));
        return hVarInvoke2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h n1(Date date) {
        return new h(new MyTabContent(null, null, null, date != null ? C1940p.j(date) : null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741815, null), I.UPDATE_SELECTED_DATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h o0(Context context, N2 n2, String str) {
        Y.Companion companion = Y.INSTANCE;
        String string = context.getString(R.string.label_reservation_completion);
        C1346t.e(string, "getString(...)");
        Y yD = companion.d(string);
        n2.reservationLogic.x(n2.reservationLogic.w());
        TicketReservationV2 ticketReservationV2F = n2.reservationLogic.f(str);
        if (ticketReservationV2F == null) {
            X8.a.a.b(new ShowDialogEvent(yD, "OlcBlurDialogFragment"));
            return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
        }
        if (!(ticketReservationV2F instanceof TicketReservationV2)) {
            return new h(new MyTabContent(null, null, null, C1911O0.P(ticketReservationV2F), n2.O0(), null, null, null, null, C1321q.e(ticketReservationV2F), 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741287, null), I.UPDATE_TVC2_TICKET);
        }
        TicketReservationV2 ticketReservationV2 = ticketReservationV2F;
        if (C1911O0.T(ticketReservationV2)) {
            X8.a.a.b(new ShowToastEvent(R.string.label_reservation_complete));
            return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
        }
        if (n2.ticketLogic.k0(new D7.j(C1321q.e(ticketReservationV2.bn()), (List) null, 2, (C1338k) null)).a().isEmpty()) {
            X8.a.a.b(new ShowDialogEvent(yD, "OlcBlurDialogFragment"));
            return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
        }
        n2.ticketLogic.V(C1321q.e(ticketReservationV2F));
        n2.ticketLogic.v0(true);
        List listE = C1321q.e(ticketReservationV2.bn());
        Date dateIn = ticketReservationV2.in();
        List listO = n2.ticketLogic.O(listE);
        ArrayList arrayList = new ArrayList();
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            TicketInfoV7 ticketInfoV7Bn = ((TicketGroupTicketV3) it.next()).bn();
            if (ticketInfoV7Bn != null) {
                arrayList.add(ticketInfoV7Bn);
            }
        }
        p079za.q qVar = new p079za.q(dateIn, arrayList);
        X8.a.a.b(new ShowToastEvent(R.string.label_reservation_complete));
        return new h(new MyTabContent(null, null, null, (Date) qVar.c(), n2.O0(), null, null, qVar, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741671, null), I.UPDATE_TVC2_TICKET);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h p1(final boolean z, final N2 n2) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.add(jp.tokyodisneyresort.portalapp.utils.O.d("MyTabContentActionCreator", new Ka.a() { // from class: x8.E2
            @Override // Ka.a
            public final Object invoke() {
                return N2.q1(this.a, z);
            }
        }));
        arrayList.add(jp.tokyodisneyresort.portalapp.utils.O.d("MyTabContentActionCreator", new Ka.a() { // from class: x8.F2
            @Override // Ka.a
            public final Object invoke() {
                return N2.r1(this.a);
            }
        }));
        if (z) {
            arrayList.add(jp.tokyodisneyresort.portalapp.utils.O.d("MyTabContentActionCreator", new Ka.a() { // from class: x8.G2
                @Override // Ka.a
                public final Object invoke() {
                    return N2.s1(this.a);
                }
            }));
        }
        Exception excK = C1946s.k(arrayList);
        if (excK == null) {
            return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
        }
        throw excK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h q0(N2 n2, String str, final Context context, Date date) {
        n2.reservationLogic.x(n2.reservationLogic.w());
        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: x8.C2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return N2.r0(context, (Y.a) obj);
            }
        });
        TicketReservationV2 ticketReservationV2Z = n2.ticketLogic.z(str);
        Boolean boolValueOf = ticketReservationV2Z != null ? Boolean.valueOf(C1911O0.T(ticketReservationV2Z)) : null;
        if (C1346t.a(boolValueOf, Boolean.TRUE)) {
            X8.a.a.b(new ShowSnackbarEvent(p058ta.l.CHANGED.j(context)));
            return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
        }
        if (!C1346t.a(boolValueOf, Boolean.FALSE)) {
            h<MyTabContent> hVarInvoke = n2.f1(context, true, date, true).invoke();
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
            return hVarInvoke;
        }
        if (n2.ticketLogic.k0(new D7.j(C1321q.e(ticketReservationV2Z.bn()), (List) null, 2, (C1338k) null)).a().isEmpty()) {
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
            return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
        }
        n2.ticketLogic.V(C1321q.e(ticketReservationV2Z));
        n2.ticketLogic.v0(true);
        h<MyTabContent> hVarInvoke2 = n2.f1(context, true, date, true).invoke();
        X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
        return hVarInvoke2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q1(N2 n2, boolean z) {
        n2.ticketLogic.v0(z);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r0(Context context, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(context.getString(R.string.label_ticket_reservation_changed));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r1(N2 n2) {
        n2.ticketLogic.u0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s1(N2 n2) {
        n2.fastPassLogic.O(n2.fastPassLogic.z());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h t0(N2 n2) {
        n2.mobileOrderLogic.q(n2.mobileOrderLogic.n());
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h u1(N2 n2) {
        n2.fastPassLogic.O(n2.fastPassLogic.z());
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null), I.IGNORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h v0(N2 n2) {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, n2.ticketAndHistoryLogic.e(), null, null, null, null, null, false, null, 1069547519, null), I.UPDATE_EXPERIENCE_PHOTOS_NEW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h w1(N2 n2, String str) {
        MobileOrderOrderInfo mobileOrderOrderInfoG = n2.mobileOrderLogic.g(str);
        Restaurant restaurantC = n2.facilityLogic.C(mobileOrderOrderInfoG != null ? mobileOrderOrderInfoG.a4() : null);
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, (mobileOrderOrderInfoG == null || restaurantC == null) ? C1321q.k() : C1321q.e(new b8.i(mobileOrderOrderInfoG, restaurantC)), 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741311, null), I.UPDATE_NEW_RESERVATIONS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h x0(N2 n2) {
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, n2.ticketAndHistoryLogic.f(), null, null, null, null, null, null, null, null, null, false, null, 1073479679, null), I.IGNORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h y1(N2 n2, String str) {
        List listK;
        List listO = n2.reservationLogic.o(str);
        if (listO != null) {
            listK = new ArrayList();
            for (Object obj : listO) {
                if (!C1911O0.S((P7.e) obj)) {
                    listK.add(obj);
                }
            }
        } else {
            listK = C1321q.k();
        }
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, listK, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741311, null), I.UPDATE_NEW_RESERVATIONS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h z0(N2 n2, Bundle bundle) {
        ReservationHistoriesResponseV2 reservationHistoriesResponseV2W = n2.reservationLogic.w();
        n2.reservationLogic.x(reservationHistoriesResponseV2W);
        return new h(new MyTabContent(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, reservationHistoriesResponseV2W, bundle, null, null, null, null, null, null, null, null, false, null, 1072955391, null), I.UPDATE_RESERVATION_FOR_TVC2);
    }

    public final Ka.a<h<MyTabContent>> A0(final String receiptNo) {
        C1346t.f(receiptNo, "receiptNo");
        return new Ka.a() { // from class: x8.I2
            @Override // Ka.a
            public final Object invoke() {
                return N2.B0(this.a, receiptNo);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> B1(final String entitlementId) {
        return new Ka.a() { // from class: x8.c2
            @Override // Ka.a
            public final Object invoke() {
                return N2.C1(entitlementId, this);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> C0() {
        return new Ka.a() { // from class: x8.U1
            @Override // Ka.a
            public final Object invoke() {
                return N2.D0(this.a);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> D1() {
        return new Ka.a() { // from class: x8.k2
            @Override // Ka.a
            public final Object invoke() {
                return N2.E1(this.a);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> E0(final Date date) {
        return new Ka.a() { // from class: x8.d2
            @Override // Ka.a
            public final Object invoke() {
                return N2.F0(date, this);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> F1(final p079za.q<? extends Date, ? extends List<String>> registeredTicketInfo) {
        return new Ka.a() { // from class: x8.T1
            @Override // Ka.a
            public final Object invoke() {
                return N2.G1(registeredTicketInfo, this);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> G0(final String entitlementId) {
        C1346t.f(entitlementId, "entitlementId");
        return new Ka.a() { // from class: x8.Y1
            @Override // Ka.a
            public final Object invoke() {
                return N2.H0(this.a, entitlementId);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> H1(final boolean isLoggedIn) {
        return new Ka.a() { // from class: x8.y2
            @Override // Ka.a
            public final Object invoke() {
                return N2.I1(this.a, isLoggedIn);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> I0() {
        return new Ka.a() { // from class: x8.m2
            @Override // Ka.a
            public final Object invoke() {
                return N2.J0(this.a);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> K0() {
        return new Ka.a() { // from class: x8.p2
            @Override // Ka.a
            public final Object invoke() {
                return N2.L0(this.a);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> M0(final Date date) {
        return new Ka.a() { // from class: x8.B2
            @Override // Ka.a
            public final Object invoke() {
                return N2.N0(date, this);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> P0() {
        return new Ka.a() { // from class: x8.b2
            @Override // Ka.a
            public final Object invoke() {
                return N2.Q0(this.a);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> R0() {
        return new Ka.a() { // from class: x8.u2
            @Override // Ka.a
            public final Object invoke() {
                return N2.S0(this.a);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> T0(final Date date) {
        C1346t.f(date, "date");
        return new Ka.a() { // from class: x8.Z1
            @Override // Ka.a
            public final Object invoke() {
                return N2.U0(this.a, date);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> V(final int itemPosition) {
        return new Ka.a() { // from class: x8.J2
            @Override // Ka.a
            public final Object invoke() {
                return N2.W(itemPosition);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> V0() {
        return new Ka.a() { // from class: x8.q2
            @Override // Ka.a
            public final Object invoke() {
                return N2.W0(this.a);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> X(final boolean isNeededTicketDeleteNotice) {
        return new Ka.a() { // from class: x8.o2
            @Override // Ka.a
            public final Object invoke() {
                return N2.Y(isNeededTicketDeleteNotice);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> X0(final Date date) {
        return new Ka.a() { // from class: x8.g2
            @Override // Ka.a
            public final Object invoke() {
                return N2.Y0(this.a, date);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> Z() {
        return new Ka.a() { // from class: x8.A2
            @Override // Ka.a
            public final Object invoke() {
                return N2.a0();
            }
        };
    }

    public final Ka.a<h<MyTabContent>> Z0() {
        return new Ka.a() { // from class: x8.v2
            @Override // Ka.a
            public final Object invoke() {
                return N2.a1(this.a);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> b0() {
        return new Ka.a() { // from class: x8.X1
            @Override // Ka.a
            public final Object invoke() {
                return N2.c0();
            }
        };
    }

    public final Ka.a<h<MyTabContent>> b1(final String invitationCode) {
        C1346t.f(invitationCode, "invitationCode");
        return new Ka.a() { // from class: x8.z2
            @Override // Ka.a
            public final Object invoke() {
                return N2.c1(invitationCode, this);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> d0() {
        return new Ka.a() { // from class: x8.S1
            @Override // Ka.a
            public final Object invoke() {
                return N2.e0();
            }
        };
    }

    public final Ka.a<h<MyTabContent>> d1(final List<? extends p058ta.l> ticketDeleteTypes) {
        C1346t.f(ticketDeleteTypes, "ticketDeleteTypes");
        return new Ka.a() { // from class: x8.j2
            @Override // Ka.a
            public final Object invoke() {
                return N2.e1(ticketDeleteTypes);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> f0() {
        return new Ka.a() { // from class: x8.r2
            @Override // Ka.a
            public final Object invoke() {
                return N2.g0();
            }
        };
    }

    public final Ka.a<h<MyTabContent>> f1(final Context context, final boolean isLoggedIn, final Date date, final boolean fromTvc2) {
        C1346t.f(context, "context");
        return new Ka.a() { // from class: x8.K2
            @Override // Ka.a
            public final Object invoke() {
                return N2.h1(isLoggedIn, this, date, fromTvc2, context);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> h0() {
        return new Ka.a() { // from class: x8.w2
            @Override // Ka.a
            public final Object invoke() {
                return N2.i0();
            }
        };
    }

    public final Ka.a<h<MyTabContent>> i1(final PhotoPendingPurchaseData photoPendingPurchaseData) {
        C1346t.f(photoPendingPurchaseData, "photoPendingPurchaseData");
        return new Ka.a() { // from class: x8.e2
            @Override // Ka.a
            public final Object invoke() {
                return N2.j1(this.a, photoPendingPurchaseData);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> j0() {
        return new Ka.a() { // from class: x8.H2
            @Override // Ka.a
            public final Object invoke() {
                return N2.k0();
            }
        };
    }

    public final Ka.a<h<MyTabContent>> k1(final String purchaseToken, final String product) {
        C1346t.f(purchaseToken, "purchaseToken");
        C1346t.f(product, "product");
        return new Ka.a() { // from class: x8.M2
            @Override // Ka.a
            public final Object invoke() {
                return N2.l1(this.a, purchaseToken, product);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> l0(final String receiptNo, final Context context, final Date selectedDate) {
        C1346t.f(receiptNo, "receiptNo");
        C1346t.f(context, "context");
        return new Ka.a() { // from class: x8.h2
            @Override // Ka.a
            public final Object invoke() {
                return N2.m0(this.a, receiptNo, context, selectedDate);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> m1(final Date selectedDate) {
        return new Ka.a() { // from class: x8.W1
            @Override // Ka.a
            public final Object invoke() {
                return N2.n1(selectedDate);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> n0(final String receiptNo, final Context context) {
        C1346t.f(receiptNo, "receiptNo");
        C1346t.f(context, "context");
        return new Ka.a() { // from class: x8.f2
            @Override // Ka.a
            public final Object invoke() {
                return N2.o0(context, this, receiptNo);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> o1(final boolean isLoggedIn) {
        return new Ka.a() { // from class: x8.D2
            @Override // Ka.a
            public final Object invoke() {
                return N2.p1(isLoggedIn, this);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> p0(final String receiptNo, final Context context, final Date selectedDate) {
        C1346t.f(receiptNo, "receiptNo");
        C1346t.f(context, "context");
        return new Ka.a() { // from class: x8.t2
            @Override // Ka.a
            public final Object invoke() {
                return N2.q0(this.a, receiptNo, context, selectedDate);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> s0() {
        return new Ka.a() { // from class: x8.i2
            @Override // Ka.a
            public final Object invoke() {
                return N2.t0(this.a);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> t1() {
        return new Ka.a() { // from class: x8.a2
            @Override // Ka.a
            public final Object invoke() {
                return N2.u1(this.a);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> u0() {
        return new Ka.a() { // from class: x8.l2
            @Override // Ka.a
            public final Object invoke() {
                return N2.v0(this.a);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> v1(final String orderId) {
        C1346t.f(orderId, "orderId");
        return new Ka.a() { // from class: x8.L2
            @Override // Ka.a
            public final Object invoke() {
                return N2.w1(this.a, orderId);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> w0() {
        return new Ka.a() { // from class: x8.x2
            @Override // Ka.a
            public final Object invoke() {
                return N2.x0(this.a);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> x1(final String receiptNo) {
        C1346t.f(receiptNo, "receiptNo");
        return new Ka.a() { // from class: x8.V1
            @Override // Ka.a
            public final Object invoke() {
                return N2.y1(this.a, receiptNo);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> y0(final Bundle tvc2Data) {
        return new Ka.a() { // from class: x8.n2
            @Override // Ka.a
            public final Object invoke() {
                return N2.z0(this.a, tvc2Data);
            }
        };
    }

    public final Ka.a<h<MyTabContent>> z1(final String winningEntryRequestGroupId) {
        C1346t.f(winningEntryRequestGroupId, "winningEntryRequestGroupId");
        return new Ka.a() { // from class: x8.s2
            @Override // Ka.a
            public final Object invoke() {
                return N2.A1(this.a, winningEntryRequestGroupId);
            }
        };
    }
}
