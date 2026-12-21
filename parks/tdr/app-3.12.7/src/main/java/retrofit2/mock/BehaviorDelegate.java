package retrofit2.mock;

import Ca.e;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.concurrent.ExecutorService;
import retrofit2.Call;
import retrofit2.KotlinExtensions;
import retrofit2.Response;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class BehaviorDelegate<T> {
    private final NetworkBehavior behavior;
    private final ExecutorService executor;
    final Retrofit retrofit;
    private final Class<T> service;

    static final class CallParameterizedTypeImpl implements ParameterizedType {
        private final Type bodyType;

        CallParameterizedTypeImpl(Type type) {
            this.bodyType = type;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return new Type[]{this.bodyType};
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return Call.class;
        }
    }

    static class ServiceMethodAdapterInfo {
        final boolean isSuspend;
        final Type responseType;
        final boolean wantsResponse;

        ServiceMethodAdapterInfo(boolean z10, boolean z11, Type type) {
            this.isSuspend = z10;
            this.wantsResponse = z11;
            this.responseType = type;
        }
    }

    BehaviorDelegate(Retrofit retrofit, NetworkBehavior networkBehavior, ExecutorService executorService, Class<T> cls) {
        this.retrofit = retrofit;
        this.behavior = networkBehavior;
        this.executor = executorService;
        this.service = cls;
    }

    public static /* synthetic */ Object a(BehaviorDelegate behaviorDelegate, Call call, Object obj, Method method, Object[] objArr) {
        behaviorDelegate.getClass();
        ServiceMethodAdapterInfo serviceMethodAdapterInfo = parseServiceMethodAdapterInfo(method);
        Object objAdapt = behaviorDelegate.retrofit.callAdapter(serviceMethodAdapterInfo.responseType, method.getAnnotations()).adapt(call);
        if (!serviceMethodAdapterInfo.isSuspend) {
            return objAdapt;
        }
        Call call2 = (Call) objAdapt;
        e eVar = (e) objArr[objArr.length - 1];
        try {
            return serviceMethodAdapterInfo.wantsResponse ? KotlinExtensions.awaitResponse(call2, eVar) : KotlinExtensions.await(call2, eVar);
        } catch (Exception e10) {
            return KotlinExtensions.suspendAndThrow(e10, eVar);
        }
    }

    private static ServiceMethodAdapterInfo parseServiceMethodAdapterInfo(Method method) {
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        if (genericParameterTypes.length != 0) {
            Type type = genericParameterTypes[genericParameterTypes.length - 1];
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                try {
                    if (parameterizedType.getRawType() == e.class) {
                        Type type2 = parameterizedType.getActualTypeArguments()[0];
                        if (type2 instanceof WildcardType) {
                            type2 = ((WildcardType) type2).getLowerBounds()[0];
                        }
                        if (type2 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                            if (parameterizedType2.getRawType() == Response.class) {
                                return new ServiceMethodAdapterInfo(true, true, new CallParameterizedTypeImpl(parameterizedType2.getActualTypeArguments()[0]));
                            }
                        }
                        return new ServiceMethodAdapterInfo(true, false, new CallParameterizedTypeImpl(type2));
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
        }
        return new ServiceMethodAdapterInfo(false, false, method.getGenericReturnType());
    }

    public <R> T returning(Call<R> call) {
        final BehaviorCall behaviorCall = new BehaviorCall(this.behavior, this.executor, call);
        return (T) Proxy.newProxyInstance(this.service.getClassLoader(), new Class[]{this.service}, new InvocationHandler() { // from class: retrofit2.mock.a
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                return BehaviorDelegate.a(this.f51208a, behaviorCall, obj, method, objArr);
            }
        });
    }

    public T returningResponse(Object obj) {
        return returning(Calls.response(obj));
    }
}
