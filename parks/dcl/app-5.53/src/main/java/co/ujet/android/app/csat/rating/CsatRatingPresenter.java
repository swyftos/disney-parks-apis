package co.ujet.android.app.csat.rating;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.TaskCallbackWrapper;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.Chat;
import co.ujet.android.data.model.Communication;
import co.ujet.android.data.model.CsatSetting;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/app/csat/rating/CsatRatingPresenter;", "Lco/ujet/android/app/csat/rating/CsatRatingContract$Presenter;", "CommunicationUpdater", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CsatRatingPresenter implements CsatRatingContract.Presenter {
    public final LocalRepository a;
    public final ApiManager b;
    public final CsatRatingContract.View c;
    public Agent d;
    public Communication e;
    public int f;
    public String g;
    public boolean h;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/app/csat/rating/CsatRatingPresenter$CommunicationUpdater;", "Lco/ujet/android/data/model/Communication;", "T", "Lco/ujet/android/common/TaskCallback;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class CommunicationUpdater<T extends Communication> implements TaskCallback<T> {
        public CommunicationUpdater() {
        }

        @Override // co.ujet.android.common.TaskCallback
        public final void onTaskFailure() {
            Logger.f("Failed to get agent for rating", new Object[0]);
        }

        @Override // co.ujet.android.common.TaskCallback
        public final void onTaskSuccess(Object obj) {
            Communication communication = (Communication) obj;
            Intrinsics.checkNotNullParameter(communication, "communication");
            if (communication instanceof Call) {
                CsatRatingPresenter.this.a.getRateRepository().a((Call) communication);
            } else {
                CsatRatingPresenter.this.a.getRateRepository().a((Chat) communication);
            }
            CsatRatingPresenter.this.d = communication.getAgent();
            if (CsatRatingPresenter.this.c.isActive()) {
                CsatRatingPresenter csatRatingPresenter = CsatRatingPresenter.this;
                csatRatingPresenter.c.a(csatRatingPresenter.d);
            }
        }
    }

    public CsatRatingPresenter(LocalRepository localRepository, ApiManager apiManager, CsatRatingContract.View view) {
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = localRepository;
        this.b = apiManager;
        this.c = view;
    }

    public final void a() {
        Agent virtualAgent;
        if (!this.a.getRateRepository().b()) {
            this.a.getRateRepository().a();
            if (this.c.isActive()) {
                this.c.a();
                return;
            }
            return;
        }
        Communication communicationC = this.a.getRateRepository().c();
        if (communicationC != null) {
            if (communicationC.getAgent() != null) {
                virtualAgent = communicationC.getAgent();
            } else if (communicationC.getVirtualAgent() != null) {
                virtualAgent = communicationC.getVirtualAgent();
            } else if (communicationC instanceof Call) {
                int id = communicationC.getId();
                Call call = this.a.getCall();
                if (call == null || call.getId() != id || call.getAgent() == null) {
                    ApiManager apiManager = this.b;
                    CommunicationUpdater communicationUpdater = new CommunicationUpdater();
                    apiManager.getClass();
                    Intrinsics.checkNotNullParameter(communicationUpdater, "callback");
                    apiManager.a(id, new TaskCallbackWrapper(communicationUpdater));
                } else {
                    this.d = call.getAgent();
                    this.a.getRateRepository().a(call);
                }
            } else {
                int id2 = communicationC.getId();
                Chat chat = this.a.getChat();
                if (chat == null || chat.getId() != id2 || chat.getAgent() == null) {
                    ApiManager apiManager2 = this.b;
                    CommunicationUpdater communicationUpdater2 = new CommunicationUpdater();
                    apiManager2.getClass();
                    Intrinsics.checkNotNullParameter(communicationUpdater2, "callback");
                    apiManager2.c.a(new HttpRequest.Builder(apiManager2.d, "chats/{chatId}", HttpMethod.Get).a("chatId", Integer.valueOf(id2)).a(), Chat.class, new TaskCallbackWrapper(communicationUpdater2));
                } else {
                    this.d = chat.getAgent();
                    this.a.getRateRepository().a(chat);
                }
            }
            this.d = virtualAgent;
        } else {
            communicationC = null;
        }
        this.e = communicationC;
        b();
    }

    public final void b() {
        CsatSetting csatSettingC;
        if (this.c.isActive()) {
            int i = this.f;
            if (i < 1) {
                this.c.a(this.d, i);
                return;
            }
            Communication communication = this.e;
            if (communication == null || (csatSettingC = communication.c()) == null || !csatSettingC.b()) {
                this.c.a(this.d, this.f, this.h);
            } else {
                this.c.a(this.d, this.f, this.g, this.h);
            }
        }
    }
}
