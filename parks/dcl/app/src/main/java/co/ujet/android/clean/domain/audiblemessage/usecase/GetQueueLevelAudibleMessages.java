package co.ujet.android.clean.domain.audiblemessage.usecase;

import co.ujet.android.clean.data.audiblemessages.AudibleMessageRepositoryImpl;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.audiblemessage.AudibleMessageRepository;
import co.ujet.android.clean.domain.language.LanguageChooser;
import co.ujet.android.clean.entity.audiblemessages.QueueLevelAudibleMessages;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lco/ujet/android/clean/domain/audiblemessage/usecase/GetQueueLevelAudibleMessages;", "Lco/ujet/android/clean/domain/UseCase;", "Lco/ujet/android/clean/domain/audiblemessage/usecase/GetQueueLevelAudibleMessages$RequestValues;", "Lco/ujet/android/clean/domain/audiblemessage/usecase/GetQueueLevelAudibleMessages$ResponseValue;", "RequestValues", "ResponseValue", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class GetQueueLevelAudibleMessages extends UseCase<RequestValues, ResponseValue> {
    public final AudibleMessageRepository c;
    public final LanguageChooser d;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/clean/domain/audiblemessage/usecase/GetQueueLevelAudibleMessages$RequestValues;", "Lco/ujet/android/clean/domain/UseCase$RequestValues;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class RequestValues implements UseCase.RequestValues {
        public final boolean a = false;
        public final int b;

        public RequestValues(int i) {
            this.b = i;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/clean/domain/audiblemessage/usecase/GetQueueLevelAudibleMessages$ResponseValue;", "Lco/ujet/android/clean/domain/UseCase$ResponseValue;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class ResponseValue implements UseCase.ResponseValue {
        public final QueueLevelAudibleMessages a;

        public ResponseValue(QueueLevelAudibleMessages audibleMessages) {
            Intrinsics.checkNotNullParameter(audibleMessages, "audibleMessages");
            this.a = audibleMessages;
        }
    }

    public GetQueueLevelAudibleMessages(AudibleMessageRepositoryImpl audibleMessageRepository, LanguageChooser languageChooser) {
        Intrinsics.checkNotNullParameter(audibleMessageRepository, "audibleMessageRepository");
        Intrinsics.checkNotNullParameter(languageChooser, "languageChooser");
        this.c = audibleMessageRepository;
        this.d = languageChooser;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(final RequestValues values) {
        Intrinsics.checkNotNullParameter(values, "values");
        if (values.a) {
            this.c.a();
        }
        this.d.a(new LanguageChooser.Callback() { // from class: co.ujet.android.clean.domain.audiblemessage.usecase.GetQueueLevelAudibleMessages$$ExternalSyntheticLambda0
            @Override // co.ujet.android.clean.domain.language.LanguageChooser.Callback
            public final void a(String str) {
                GetQueueLevelAudibleMessages.a(this.f$0, values, str);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [co.ujet.android.clean.domain.audiblemessage.usecase.GetQueueLevelAudibleMessages$executeUseCase$1$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(final GetQueueLevelAudibleMessages this$0, RequestValues values, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(values, "$values");
        this$0.c.a(str, values.b, new LoadDataCallback<QueueLevelAudibleMessages>() { // from class: co.ujet.android.clean.domain.audiblemessage.usecase.GetQueueLevelAudibleMessages$executeUseCase$1$1
            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a(Object obj) {
                QueueLevelAudibleMessages audibleMessages = (QueueLevelAudibleMessages) obj;
                Intrinsics.checkNotNullParameter(audibleMessages, "audibleMessages");
                this.a.b.a(new GetQueueLevelAudibleMessages.ResponseValue(audibleMessages));
            }

            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a() {
                this.a.b.onError();
            }
        });
    }
}
