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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/clean/data/survey/SurveyRepositoryImpl;", "Lco/ujet/android/clean/domain/survey/SurveyRepository;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SurveyRepositoryImpl implements SurveyRepository {
    public static SurveyRepositoryImpl b;
    public final ApiClient a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/clean/data/survey/SurveyRepositoryImpl$Companion;", "", "Lco/ujet/android/clean/data/survey/SurveyRepositoryImpl;", "instance", "Lco/ujet/android/clean/data/survey/SurveyRepositoryImpl;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public SurveyRepositoryImpl(ApiManager apiManager) {
        Intrinsics.checkNotNullParameter(apiManager, "apiClient");
        this.a = apiManager;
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
    public final void a(String str, int i, final LoadDataCallback loadDataCallback) {
        Intrinsics.checkNotNullParameter(str, "communicationType");
        Intrinsics.checkNotNullParameter(loadDataCallback, "callback");
        this.a.a(str, i, (SurveyRepositoryImpl$getSurveyDataCallback$1) new ApiCallback<Survey>() { // from class: co.ujet.android.clean.data.survey.SurveyRepositoryImpl$getSurveyDataCallback$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Logger.a(th, "Failed to get Survey Response", new Object[0]);
                loadDataCallback.a();
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                int i2 = apiResponse.a;
                if (i2 != 200) {
                    Logger.f("Not expected response code: %d, message: %s", Integer.valueOf(i2), apiResponse.d);
                    loadDataCallback.a();
                    return;
                }
                Object obj = apiResponse.c;
                LoadDataCallback loadDataCallback2 = loadDataCallback;
                Survey survey = (Survey) obj;
                if (survey != null) {
                    loadDataCallback2.a(survey);
                } else {
                    loadDataCallback2.a();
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
    public final void a(String str, int i, HashMap map, final LoadDataCallback loadDataCallback) {
        Intrinsics.checkNotNullParameter(str, "communicationType");
        Intrinsics.checkNotNullParameter(map, "answers");
        Intrinsics.checkNotNullParameter(loadDataCallback, "callback");
        this.a.a(str, i, new SurveyRequest(map), (SurveyRepositoryImpl$sendSurveyResponseCallback$1) new ApiCallback<String>() { // from class: co.ujet.android.clean.data.survey.SurveyRepositoryImpl$sendSurveyResponseCallback$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Logger.a(th, "Failed to send Survey", new Object[0]);
                loadDataCallback.a();
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                int i2 = apiResponse.a;
                if (i2 != 200) {
                    Logger.f("Not expected response code: %d, message: %s", Integer.valueOf(i2), apiResponse.d);
                    loadDataCallback.a();
                    return;
                }
                Object obj = apiResponse.c;
                LoadDataCallback loadDataCallback2 = loadDataCallback;
                String str2 = (String) obj;
                if (str2 != null) {
                    loadDataCallback2.a(str2);
                } else {
                    loadDataCallback2.a();
                }
            }
        });
    }
}
