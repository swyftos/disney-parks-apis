package co.ujet.android.clean.data.survey;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.request.SurveyRequest;
import co.ujet.android.clean.data.ApiClient;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.survey.SurveyRepository;
import co.ujet.android.clean.entity.survey.Survey;
import co.ujet.android.libs.logger.Logger;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/clean/data/survey/SurveyRepositoryImpl;", "Lco/ujet/android/clean/domain/survey/SurveyRepository;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SurveyRepositoryImpl implements SurveyRepository {
    public static SurveyRepositoryImpl b;
    public final ApiClient a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/clean/data/survey/SurveyRepositoryImpl$Companion;", "", "Lco/ujet/android/clean/data/survey/SurveyRepositoryImpl;", "instance", "Lco/ujet/android/clean/data/survey/SurveyRepositoryImpl;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public SurveyRepositoryImpl(ApiManager apiClient) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        this.a = apiClient;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [co.ujet.android.clean.data.survey.SurveyRepositoryImpl$getSurveyDataCallback$1] */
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
    @Override // co.ujet.android.clean.domain.survey.SurveyRepository
    public final void a(String communicationType, int i, final LoadDataCallback callback) {
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a.a(communicationType, i, (SurveyRepositoryImpl$getSurveyDataCallback$1) new ApiCallback<Survey>() { // from class: co.ujet.android.clean.data.survey.SurveyRepositoryImpl$getSurveyDataCallback$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable throwable) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Logger.a(throwable, "Failed to get Survey Response", new Object[0]);
                callback.a();
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse response) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(response, "response");
                int i2 = response.a;
                if (i2 != 200) {
                    Logger.f("Not expected response code: %d, message: %s", Integer.valueOf(i2), response.d);
                    callback.a();
                    return;
                }
                Object obj = response.c;
                LoadDataCallback loadDataCallback = callback;
                Survey survey = (Survey) obj;
                if (survey != null) {
                    loadDataCallback.a(survey);
                } else {
                    loadDataCallback.a();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [co.ujet.android.clean.data.survey.SurveyRepositoryImpl$sendSurveyResponseCallback$1] */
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
    @Override // co.ujet.android.clean.domain.survey.SurveyRepository
    public final void a(String communicationType, int i, HashMap answers, final LoadDataCallback callback) {
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        Intrinsics.checkNotNullParameter(answers, "answers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a.a(communicationType, i, new SurveyRequest(answers), (SurveyRepositoryImpl$sendSurveyResponseCallback$1) new ApiCallback<String>() { // from class: co.ujet.android.clean.data.survey.SurveyRepositoryImpl$sendSurveyResponseCallback$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable throwable) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Logger.a(throwable, "Failed to send Survey", new Object[0]);
                callback.a();
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse response) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(response, "response");
                int i2 = response.a;
                if (i2 != 200) {
                    Logger.f("Not expected response code: %d, message: %s", Integer.valueOf(i2), response.d);
                    callback.a();
                    return;
                }
                Object obj = response.c;
                LoadDataCallback loadDataCallback = callback;
                String str = (String) obj;
                if (str != null) {
                    loadDataCallback.a(str);
                } else {
                    loadDataCallback.a();
                }
            }
        });
    }
}
