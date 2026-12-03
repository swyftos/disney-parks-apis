package C8;

import A8.I;
import D8.MyTabContent;
import android.util.Log;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: MyTabContentReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e0\r\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LC8/m;", "Lw8/r;", "LD8/A;", "<init>", "()V", "state", "Lp7/a;", "Lw8/i;", "action", "d", "(LD8/A;Lp7/a;)LD8/A;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "c", "(LD8/A;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LD8/A;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class m extends p066w8.r<MyTabContent> {
    @Override // p066w8.r
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public MyTabContent a(MyTabContent state, Throwable error, Ka.a<? extends p7.a<MyTabContent, p066w8.i>>[] actions, String errorTag) {
        C1346t.f(state, "state");
        C1346t.f(error, "error");
        C1346t.f(actions, "actions");
        C1346t.f(errorTag, "errorTag");
        String message = error.getMessage();
        if (message != null) {
            Log.e("MyTabContentReducer", message);
        }
        state.F(new B8.a<>(error, (Ka.a[]) Arrays.copyOf(actions, actions.length), errorTag));
        return state;
    }

    @Override // p066w8.r
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public MyTabContent b(MyTabContent state, p7.a<MyTabContent, p066w8.i> action) {
        C1346t.f(state, "state");
        C1346t.f(action, "action");
        p066w8.i iVar = (p066w8.i) action.a;
        if (iVar == I.INITIALIZE) {
            state.f0(((MyTabContent) action.b).getTicketGroup());
            state.X(((MyTabContent) action.b).r());
            state.Y(((MyTabContent) action.b).s());
            state.d0(((MyTabContent) action.b).w());
            state.b0(((MyTabContent) action.b).u());
            state.H(((MyTabContent) action.b).getExperienceShareGroup());
            state.c0(((MyTabContent) action.b).getSpotlightResponse());
            return state;
        }
        if (iVar == I.UPDATE_RESERVATION_LIST) {
            state.X(((MyTabContent) action.b).r());
            return state;
        }
        if (iVar == I.UPDATE_SMART_KEY_LIST) {
            state.b0(((MyTabContent) action.b).u());
            return state;
        }
        if (iVar == I.UPDATE_TICKET_GROUP) {
            state.f0(((MyTabContent) action.b).getTicketGroup());
            return state;
        }
        if (iVar == I.UPDATE_EXPERIENCE_SHARE_GROUP) {
            state.H(((MyTabContent) action.b).getExperienceShareGroup());
            return state;
        }
        if (iVar == I.UPDATE_SELECTABLE_USE_DATE_LIST) {
            List<Date> listS = ((MyTabContent) action.b).s();
            state.Y(listS);
            state.Z(listS.isEmpty() ? null : state.getSelectedDate());
            return state;
        }
        if (iVar == I.UPDATE_SELECTED_DATE) {
            List<Date> listS2 = state.s();
            Date selectedDate = ((MyTabContent) action.b).getSelectedDate();
            if (!C1321q.Z(listS2, selectedDate)) {
                selectedDate = (Date) C1321q.n0(listS2);
            }
            state.Z(selectedDate);
            return state;
        }
        if (iVar == I.REFRESH) {
            List<Date> listS3 = ((MyTabContent) action.b).s();
            Date selectedDate2 = state.getSelectedDate();
            if (!C1321q.Z(listS3, selectedDate2)) {
                selectedDate2 = (Date) C1321q.n0(listS3);
            }
            state.Z(selectedDate2);
            state.Y(listS3);
            state.d0(((MyTabContent) action.b).w());
            state.b0(((MyTabContent) action.b).u());
            state.P(((MyTabContent) action.b).getPhotoImageUrl());
            state.a0(((MyTabContent) action.b).getIsShowPhotoNewBadge());
            state.N(((MyTabContent) action.b).getNoticeSmartKeyDataList());
            state.c0(((MyTabContent) action.b).getSpotlightResponse());
            TicketGroupV3 ticketGroup = ((MyTabContent) action.b).getTicketGroup();
            if (ticketGroup != null) {
                state.f0(ticketGroup);
                return state;
            }
        } else {
            if (iVar == I.UPDATE_TICKET_DELETE_TYPES) {
                state.d0(((MyTabContent) action.b).w());
                state.g0(((MyTabContent) action.b).z());
                return state;
            }
            if (iVar == I.UPDATE_REGISTERED_TICKET_INFO) {
                state.T(((MyTabContent) action.b).n());
                return state;
            }
            if (iVar == I.UPDATE_NEW_RESERVATIONS) {
                state.M(((MyTabContent) action.b).g());
                return state;
            }
            if (iVar == I.UPDATE_RESERVATION_ADD_POSITION) {
                state.V(((MyTabContent) action.b).getReservationAddPosition());
                return state;
            }
            if (iVar == I.CHANGE_TICKET_DELETE_NOTICE_FLAG) {
                state.L(((MyTabContent) action.b).getIsNeededTicketNotice());
                return state;
            }
            if (iVar == I.CHECK_SAME_RESERVATION_EXIST) {
                state.W(((MyTabContent) action.b).getIsReservationExisted());
                return state;
            }
            if (iVar == I.CLEAR_ERROR) {
                state.F(null);
                return state;
            }
            if (iVar == I.CLEAR_TICKET_SPECIFIC_CATEGORIES) {
                state.g0(C1321q.k());
                return state;
            }
            if (iVar == I.UPDATE_PHOTO_URL) {
                state.P(((MyTabContent) action.b).getPhotoImageUrl());
                return state;
            }
            if (iVar == I.UPDATE_SHOW_PHOTO_NEW_BADGE) {
                state.a0(((MyTabContent) action.b).getIsShowPhotoNewBadge());
                return state;
            }
            if (iVar == I.UPDATE_PHOTO_KEY_REQUEST_RESULT) {
                state.Q(((MyTabContent) action.b).getPhotoKeyRequestResult());
                return state;
            }
            if (iVar == I.UPDATE_EXPERIENCE_SHARE_INVITED_GROUP) {
                state.K(((MyTabContent) action.b).getInvitedExperienceShareGroup());
                return state;
            }
            if (iVar == I.CLEAR_EXPERIENCE_SHARE_INVITED_GROUP) {
                state.K(null);
                return state;
            }
            if (iVar == I.UPDATE_SPOTLIGHT) {
                state.c0(((MyTabContent) action.b).getSpotlightResponse());
                return state;
            }
            if (iVar == I.PHOTO_PENDING_PURCHASE_REQUESTED) {
                state.S(((MyTabContent) action.b).getPhotoPendingPurchaseData());
                return state;
            }
            if (iVar == I.CHECKOUT_REQUESTED) {
                state.O(((MyTabContent) action.b).getPendingPurchaseToken());
                return state;
            }
            if (iVar == I.PHOTO_PENDING_PURCHASE_CLEARED) {
                state.S(null);
                return state;
            }
            if (iVar == I.CHECKOUT_REQUESTED_TOKEN_CLEARED) {
                state.O(null);
                return state;
            }
            if (iVar == I.UPDATE_RESERVATION_FOR_TVC2) {
                state.h0(((MyTabContent) action.b).getTvc2Data());
                state.U(((MyTabContent) action.b).getReservation());
                return state;
            }
            if (iVar == I.UPDATE_TVC2_TICKET) {
                boolean Z = C1321q.Z(((MyTabContent) action.b).s(), ((MyTabContent) action.b).getSelectedDate());
                state.T(((MyTabContent) action.b).n());
                state.Z(Z ? ((MyTabContent) action.b).getSelectedDate() : (Date) C1321q.n0(((MyTabContent) action.b).s()));
                state.M(((MyTabContent) action.b).g());
                state.Y(((MyTabContent) action.b).s());
                return state;
            }
            if (iVar == I.GET_RADIO_NODE_OPT_IN_PREFERENCE) {
                state.G(((MyTabContent) action.b).getIsEnabledRadioNodeOptIn());
                return state;
            }
            if (iVar == I.GET_FAST_PASS_NONSTANDARD_INFO) {
                state.J(((MyTabContent) action.b).getFastPassNonStandardInfo());
            }
        }
        return state;
    }
}
