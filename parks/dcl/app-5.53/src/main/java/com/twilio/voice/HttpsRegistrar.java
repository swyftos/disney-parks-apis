package com.twilio.voice;

import android.os.Handler;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class HttpsRegistrar {
    static final String DEFAULT_REGISTRATION_FAILED_MESSAGE = "Registration failed";
    static final String DEFAULT_UNREGISTRATION_FAILED_MESSAGE = "Unregistration failed";
    static final String JSON_CODE_KEY = "code";
    static final String JSON_MESSAGE_KEY = "message";
    private static final String REGISTRATION_ID_LOCATION = "Location";

    private HttpsRegistrar() {
    }

    public static void register(String str, String str2, String str3, RegistrarListener registrarListener) {
        register(str, str2, str3, false, registrarListener);
    }

    public static void register(final String str, final String str2, final String str3, final boolean z, final RegistrarListener registrarListener) {
        final String strGenerateGUID = SidUtil.generateGUID("RQ", str);
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        final Handler handlerCreateHandler = Utils.createHandler();
        executorServiceNewCachedThreadPool.execute(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                HttpsRegistrar.m2478$r8$lambda$h32JMUwLhG_F7VBEppXoDQHm8(str, str3, strGenerateGUID, str2, z, handlerCreateHandler, registrarListener);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$-h32JMUwL-hG_F7VBEppXoDQHm8, reason: not valid java name */
    public static /* synthetic */ void m2478$r8$lambda$h32JMUwLhG_F7VBEppXoDQHm8(String str, String str2, String str3, String str4, boolean z, Handler handler, final RegistrarListener registrarListener) {
        String str5 = DEFAULT_REGISTRATION_FAILED_MESSAGE;
        try {
            try {
                HttpsURLConnection httpsURLConnectionCreate = VoiceURLConnection.create(str, str2, VoiceURLConnection.METHOD_TYPE_POST);
                httpsURLConnectionCreate.addRequestProperty("X-Twilio-Request-Id", str3);
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnectionCreate.getOutputStream());
                outputStreamWriter.write(str4);
                outputStreamWriter.close();
                int responseCode = httpsURLConnectionCreate.getResponseCode();
                String responseMessage = httpsURLConnectionCreate.getResponseMessage();
                if (responseCode == 201) {
                    final String headerField = httpsURLConnectionCreate.getHeaderField(REGISTRATION_ID_LOCATION);
                    if (headerField != null) {
                        if (!z) {
                            publishRegistrationSuccessfulEvent(str, str3, EventGroupType.REGISTRATION_EVENT_GROUP);
                        }
                        handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda4
                            @Override // java.lang.Runnable
                            public final void run() {
                                registrarListener.onSuccess(headerField);
                            }
                        });
                    } else {
                        final String str6 = z ? DEFAULT_UNREGISTRATION_FAILED_MESSAGE : DEFAULT_REGISTRATION_FAILED_MESSAGE;
                        publishError(z, str, str3, responseCode, responseMessage);
                        handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda5
                            @Override // java.lang.Runnable
                            public final void run() {
                                registrarListener.onError(new RegistrationException(RegistrationException.EXCEPTION_REGISTRATION_ERROR, str6, "Registration Location is null"));
                            }
                        });
                    }
                } else {
                    JSONObject jSONObjectProcessJSONError = processJSONError(httpsURLConnectionCreate.getErrorStream());
                    final RegistrationException registrationExceptionHandleHttpErrorCode = handleHttpErrorCode(z, responseCode, jSONObjectProcessJSONError.getInt("code"), jSONObjectProcessJSONError.getString("message"), responseMessage);
                    publishError(z, str, str3, registrationExceptionHandleHttpErrorCode.getErrorCode(), registrationExceptionHandleHttpErrorCode.getMessage() + " : " + registrationExceptionHandleHttpErrorCode.getExplanation());
                    handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda6
                        @Override // java.lang.Runnable
                        public final void run() {
                            registrarListener.onError(registrationExceptionHandleHttpErrorCode);
                        }
                    });
                }
                VoiceURLConnection.release(httpsURLConnectionCreate);
            } catch (Exception e) {
                handleException(Boolean.valueOf(z), e, null, handler, registrarListener);
                if (z) {
                    str5 = DEFAULT_UNREGISTRATION_FAILED_MESSAGE;
                }
                publishError(z, str, str3, RegistrationException.EXCEPTION_REGISTRATION_ERROR, str5 + " : " + e.getMessage());
                VoiceURLConnection.release(null);
            }
        } catch (Throwable th) {
            VoiceURLConnection.release(null);
            throw th;
        }
    }

    public static void unregister(final String str, final String str2, final RegistrarListener registrarListener) {
        final String strGenerateGUID = SidUtil.generateGUID("RQ", str);
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        final Handler handlerCreateHandler = Utils.createHandler();
        executorServiceNewCachedThreadPool.execute(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                HttpsRegistrar.$r8$lambda$dAcHzIZu2Z7VjqQACR035t6j7og(str, str2, strGenerateGUID, handlerCreateHandler, registrarListener);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$dAcHzIZu2Z7VjqQACR035t6j7og(String str, String str2, String str3, Handler handler, final RegistrarListener registrarListener) {
        try {
            try {
                HttpsURLConnection httpsURLConnectionCreate = VoiceURLConnection.create(str, str2, VoiceURLConnection.METHOD_TYPE_DELETE);
                httpsURLConnectionCreate.addRequestProperty("X-Twilio-Request-Id", str3);
                httpsURLConnectionCreate.connect();
                int responseCode = httpsURLConnectionCreate.getResponseCode();
                String responseMessage = httpsURLConnectionCreate.getResponseMessage();
                if (responseCode == 200 || responseCode == 204) {
                    publishRegistrationSuccessfulEvent(str, str3, "unregistration");
                    handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda7
                        @Override // java.lang.Runnable
                        public final void run() {
                            registrarListener.onSuccess(null);
                        }
                    });
                } else {
                    JSONObject jSONObjectProcessJSONError = processJSONError(httpsURLConnectionCreate.getErrorStream());
                    final RegistrationException registrationExceptionHandleHttpErrorCode = handleHttpErrorCode(true, responseCode, jSONObjectProcessJSONError.getInt("code"), jSONObjectProcessJSONError.getString("message"), responseMessage);
                    publishRegistrationErrorEvent(str, str3, "unregistration-error", registrationExceptionHandleHttpErrorCode.getErrorCode(), registrationExceptionHandleHttpErrorCode.getMessage() + " : " + registrationExceptionHandleHttpErrorCode.getExplanation());
                    handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda8
                        @Override // java.lang.Runnable
                        public final void run() {
                            registrarListener.onError(registrationExceptionHandleHttpErrorCode);
                        }
                    });
                }
                VoiceURLConnection.release(httpsURLConnectionCreate);
            } catch (Exception e) {
                handleException(Boolean.TRUE, e, null, handler, registrarListener);
                publishError(true, str, str3, RegistrationException.EXCEPTION_REGISTRATION_ERROR, DEFAULT_UNREGISTRATION_FAILED_MESSAGE + " : " + e.getMessage());
                VoiceURLConnection.release(null);
            }
        } catch (Throwable th) {
            VoiceURLConnection.release(null);
            throw th;
        }
    }

    private static void handleException(final Boolean bool, final Exception exc, HttpsURLConnection httpsURLConnection, Handler handler, final RegistrarListener registrarListener) {
        final String str;
        if (bool.booleanValue()) {
            str = DEFAULT_UNREGISTRATION_FAILED_MESSAGE;
        } else {
            str = DEFAULT_REGISTRATION_FAILED_MESSAGE;
        }
        if (httpsURLConnection != null) {
            try {
                JSONObject jSONObjectProcessJSONError = processJSONError(httpsURLConnection.getErrorStream());
                final int i = jSONObjectProcessJSONError.getInt("code");
                final String string = jSONObjectProcessJSONError.getString("message");
                handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        registrarListener.onError(HttpsRegistrar.handleHttpAuthErrorCode(bool.booleanValue(), i, string));
                    }
                });
                return;
            } catch (Exception unused) {
                handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        registrarListener.onError(new RegistrationException(RegistrationException.EXCEPTION_REGISTRATION_ERROR, str, exc.getMessage()));
                    }
                });
                return;
            }
        }
        handler.post(new Runnable() { // from class: com.twilio.voice.HttpsRegistrar$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                registrarListener.onError(new RegistrationException(RegistrationException.EXCEPTION_REGISTRATION_ERROR, str, exc.getMessage()));
            }
        });
    }

    static RegistrationException handleHttpErrorCode(boolean z, int i, int i2, String str, String str2) {
        String str3;
        String explanation;
        String explanation2;
        String explanation3;
        String explanation4;
        String explanation5;
        String explanation6;
        String explanation7;
        String explanation8;
        String explanation9;
        String explanation10;
        String explanation11;
        if (z) {
            str3 = DEFAULT_UNREGISTRATION_FAILED_MESSAGE;
        } else {
            str3 = DEFAULT_REGISTRATION_FAILED_MESSAGE;
        }
        String str4 = String.valueOf(i2) + " : " + str;
        if (i == 400) {
            VoiceException voiceException = VoiceException.BadRequestException;
            int errorCode = voiceException.getErrorCode();
            String message = voiceException.getMessage();
            if (str != null) {
                explanation = i2 + " : " + str;
            } else {
                explanation = voiceException.getExplanation();
            }
            return new RegistrationException(errorCode, message, explanation);
        }
        if (i == 401) {
            return handleHttpAuthErrorCode(z, i2, str);
        }
        if (i == 403) {
            VoiceException voiceException2 = VoiceException.ForbiddenException;
            int errorCode2 = voiceException2.getErrorCode();
            String message2 = voiceException2.getMessage();
            if (str != null) {
                explanation2 = i2 + " : " + str;
            } else {
                explanation2 = voiceException2.getExplanation();
            }
            return new RegistrationException(errorCode2, message2, explanation2);
        }
        if (i == 404) {
            VoiceException voiceException3 = VoiceException.NotFoundException;
            int errorCode3 = voiceException3.getErrorCode();
            String message3 = voiceException3.getMessage();
            if (str != null) {
                explanation3 = i2 + " : " + str;
            } else {
                explanation3 = voiceException3.getExplanation();
            }
            return new RegistrationException(errorCode3, message3, explanation3);
        }
        if (i == 408) {
            VoiceException voiceException4 = VoiceException.RequestTimeoutException;
            int errorCode4 = voiceException4.getErrorCode();
            String message4 = voiceException4.getMessage();
            if (str != null) {
                explanation4 = i2 + " : " + str;
            } else {
                explanation4 = voiceException4.getExplanation();
            }
            return new RegistrationException(errorCode4, message4, explanation4);
        }
        if (i == 409) {
            RegistrationException registrationException = RegistrationException.ConflictException;
            int errorCode5 = registrationException.getErrorCode();
            String message5 = registrationException.getMessage();
            if (str != null) {
                explanation5 = i2 + " : " + str;
            } else {
                explanation5 = registrationException.getExplanation();
            }
            return new RegistrationException(errorCode5, message5, explanation5);
        }
        if (i == 426) {
            RegistrationException registrationException2 = RegistrationException.UpgradeRequiredException;
            int errorCode6 = registrationException2.getErrorCode();
            String message6 = registrationException2.getMessage();
            if (str != null) {
                explanation6 = i2 + " : " + str;
            } else {
                explanation6 = registrationException2.getExplanation();
            }
            return new RegistrationException(errorCode6, message6, explanation6);
        }
        if (i == 429) {
            RegistrationException registrationException3 = RegistrationException.TooManyRequestException;
            int errorCode7 = registrationException3.getErrorCode();
            String message7 = registrationException3.getMessage();
            if (str != null) {
                explanation7 = i2 + " : " + str;
            } else {
                explanation7 = registrationException3.getExplanation();
            }
            return new RegistrationException(errorCode7, message7, explanation7);
        }
        if (i == 500) {
            VoiceException voiceException5 = VoiceException.InternalServerErrorException;
            int errorCode8 = voiceException5.getErrorCode();
            String message8 = voiceException5.getMessage();
            if (str != null) {
                explanation8 = i2 + " : " + str;
            } else {
                explanation8 = voiceException5.getExplanation();
            }
            return new RegistrationException(errorCode8, message8, explanation8);
        }
        switch (i) {
            case 502:
                VoiceException voiceException6 = VoiceException.BadGatewayException;
                int errorCode9 = voiceException6.getErrorCode();
                String message9 = voiceException6.getMessage();
                if (str != null) {
                    explanation9 = i2 + " : " + str;
                } else {
                    explanation9 = voiceException6.getExplanation();
                }
                return new RegistrationException(errorCode9, message9, explanation9);
            case 503:
                VoiceException voiceException7 = VoiceException.ServiceUnavailableException;
                int errorCode10 = voiceException7.getErrorCode();
                String message10 = voiceException7.getMessage();
                if (str != null) {
                    explanation10 = i2 + " : " + str;
                } else {
                    explanation10 = voiceException7.getExplanation();
                }
                return new RegistrationException(errorCode10, message10, explanation10);
            case 504:
                VoiceException voiceException8 = VoiceException.GatewayTimeoutException;
                int errorCode11 = voiceException8.getErrorCode();
                String message11 = voiceException8.getMessage();
                if (str != null) {
                    explanation11 = i2 + " : " + str;
                } else {
                    explanation11 = voiceException8.getExplanation();
                }
                return new RegistrationException(errorCode11, message11, explanation11);
            default:
                if (i2 == 0) {
                    str4 = String.valueOf(i) + " : " + str2;
                }
                return new RegistrationException(RegistrationException.EXCEPTION_REGISTRATION_ERROR, str3, str4);
        }
    }

    private static RegistrationException handleHttpAuthErrorCode(boolean z, int i, String str) {
        String str2 = i + " : " + str;
        if (i != 20151 && i != 20157 && i != 20403 && i != 51007) {
            switch (i) {
                case VoiceException.EXCEPTION_INVALID_ACCESS_TOKEN /* 20101 */:
                case VoiceException.EXCEPTION_INVALID_ACCESS_TOKEN_HEADER /* 20102 */:
                case VoiceException.EXCEPTION_INVALID_ISSUER_SUBJECT /* 20103 */:
                case VoiceException.EXCEPTION_INVALID_ACCESS_TOKEN_EXPIRY /* 20104 */:
                case VoiceException.EXCEPTION_INVALID_ACCESS_TOKEN_NOT_VALID_YET /* 20105 */:
                case VoiceException.EXCEPTION_INVALID_ACCESS_TOKEN_GRANT /* 20106 */:
                case VoiceException.EXCEPTION_INVALID_SIGNATURE /* 20107 */:
                    break;
                default:
                    if (!z) {
                        return new RegistrationException(RegistrationException.EXCEPTION_REGISTRATION_ERROR, DEFAULT_REGISTRATION_FAILED_MESSAGE, str2);
                    }
                    return new RegistrationException(RegistrationException.EXCEPTION_REGISTRATION_ERROR, DEFAULT_UNREGISTRATION_FAILED_MESSAGE, str2);
            }
        }
        return new RegistrationException(i, str, str2);
    }

    private static JSONObject processJSONError(InputStream inputStream) throws JSONException, IOException {
        StringBuilder sb = new StringBuilder();
        if (inputStream != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append('\n');
            }
            bufferedReader.close();
        }
        return new JSONObject(sb.toString());
    }

    private static void publishError(boolean z, String str, String str2, int i, String str3) {
        if (!z) {
            publishRegistrationErrorEvent(str, str2, "registration-error", i, str3);
        } else {
            publishRegistrationErrorEvent(str, str2, "unregistration-registration-error", i, str3);
        }
    }

    private static void publishRegistrationErrorEvent(String str, String str2, String str3, int i, String str4) {
        EventPublisher eventPublisher = new EventPublisher(Constants.getClientSdkProductName(), str);
        try {
            JSONObject payload = new EventPayload.Builder().productName(Constants.getClientSdkProductName()).requestId(str2).errorCode(Long.valueOf(i)).errorMessage(str4).payLoadType("application/json").build().getPayload();
            Constants.SeverityLevel severityLevel = Constants.SeverityLevel.ERROR;
            eventPublisher.publish(severityLevel, EventGroupType.REGISTRATION_EVENT_GROUP, str3, eventPublisher.createEvent(severityLevel, EventGroupType.REGISTRATION_EVENT_GROUP, str3, payload));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void publishRegistrationSuccessfulEvent(String str, String str2, String str3) {
        EventPublisher eventPublisher = new EventPublisher(Constants.getClientSdkProductName(), str);
        try {
            JSONObject payload = new EventPayload.Builder().productName(Constants.getClientSdkProductName()).requestId(str2).payLoadType("application/json").build().getPayload();
            Constants.SeverityLevel severityLevel = Constants.SeverityLevel.INFO;
            eventPublisher.publish(severityLevel, EventGroupType.REGISTRATION_EVENT_GROUP, str3, eventPublisher.createEvent(severityLevel, EventGroupType.REGISTRATION_EVENT_GROUP, str3, payload));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
