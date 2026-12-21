package co.ujet.android.clean.data.audiblemessages;

import co.ujet.android.clean.data.audiblemessages.source.AudibleMessageLocalDataSource;
import co.ujet.android.clean.data.audiblemessages.source.AudibleMessageRemoteDataSource;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.audiblemessage.AudibleMessageRepository;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetQueueLevelAudibleMessages$executeUseCase$1$1;
import co.ujet.android.clean.entity.audiblemessages.AudibleMessages;
import co.ujet.android.clean.entity.audiblemessages.QueueLevelAudibleMessages;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class AudibleMessageRepositoryImpl implements AudibleMessageRepository {
    public static WeakReference d;
    public final AudibleMessageDataSource a;
    public final AudibleMessageDataSource b;
    public boolean c;

    public AudibleMessageRepositoryImpl(AudibleMessageLocalDataSource audibleMessageLocalDataSource, AudibleMessageRemoteDataSource audibleMessageRemoteDataSource) {
        this.a = audibleMessageLocalDataSource;
        this.b = audibleMessageRemoteDataSource;
    }

    @Override // co.ujet.android.clean.domain.audiblemessage.AudibleMessageRepository
    public final void a(final String str, final LoadDataCallback loadDataCallback) {
        AudibleMessageDataSource audibleMessageDataSource;
        LoadDataCallback<AudibleMessages> loadDataCallback2;
        if (this.c) {
            audibleMessageDataSource = this.b;
            loadDataCallback2 = new LoadDataCallback<AudibleMessages>() { // from class: co.ujet.android.clean.data.audiblemessages.AudibleMessageRepositoryImpl.1
                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a(Object obj) {
                    AudibleMessages audibleMessages = (AudibleMessages) obj;
                    AudibleMessageRepositoryImpl audibleMessageRepositoryImpl = AudibleMessageRepositoryImpl.this;
                    audibleMessageRepositoryImpl.c = false;
                    audibleMessageRepositoryImpl.a.a(str, audibleMessages);
                    loadDataCallback.a(audibleMessages);
                }

                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a() {
                    loadDataCallback.a();
                }
            };
        } else {
            audibleMessageDataSource = this.a;
            loadDataCallback2 = new LoadDataCallback<AudibleMessages>() { // from class: co.ujet.android.clean.data.audiblemessages.AudibleMessageRepositoryImpl.2
                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a(Object obj) {
                    loadDataCallback.a((AudibleMessages) obj);
                }

                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a() {
                    AudibleMessageRepositoryImpl.this.b.a(str, loadDataCallback);
                }
            };
        }
        audibleMessageDataSource.a(str, loadDataCallback2);
    }

    @Override // co.ujet.android.clean.domain.audiblemessage.AudibleMessageRepository
    public final void a(String str, int i, final GetQueueLevelAudibleMessages$executeUseCase$1$1 getQueueLevelAudibleMessages$executeUseCase$1$1) {
        this.b.a(str, i, new LoadDataCallback<QueueLevelAudibleMessages>() { // from class: co.ujet.android.clean.data.audiblemessages.AudibleMessageRepositoryImpl.3
            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a(Object obj) {
                getQueueLevelAudibleMessages$executeUseCase$1$1.a((QueueLevelAudibleMessages) obj);
            }

            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a() {
                getQueueLevelAudibleMessages$executeUseCase$1$1.a();
            }
        });
    }

    @Override // co.ujet.android.clean.domain.audiblemessage.AudibleMessageRepository
    public final void a() {
        this.c = true;
    }
}
