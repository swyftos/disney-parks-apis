package co.ujet.android.clean.domain.email.usecase;

import android.text.TextUtils;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.email.EmailRepository;
import co.ujet.android.clean.entity.email.EmailResponse;
import co.ujet.android.commons.domain.MediaFile;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class SendEmail extends UseCase<RequestValues, ResponseValue> {
    public final EmailRepository c;

    public static final class RequestValues implements UseCase.RequestValues {
        public final HashMap a;
        public final MediaFile[] b;
        public final String c;

        public RequestValues(String str, String str2, String str3, String str4, String str5, MediaFile[] mediaFileArr) {
            HashMap map = new HashMap();
            this.a = map;
            map.put("end_user_email", str);
            map.put("email_body", str2);
            map.put("menu_id", str4);
            map.put("lang", str5);
            if (!TextUtils.isEmpty(str3)) {
                map.put("end_user_name", str3);
            }
            this.b = mediaFileArr;
            this.c = "email_attachments[]";
        }
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
        public final EmailResponse a;

        public ResponseValue(EmailResponse emailResponse) {
            this.a = emailResponse;
        }
    }

    public SendEmail(EmailRepository emailRepository) {
        this.c = emailRepository;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        RequestValues requestValues2 = (RequestValues) requestValues;
        this.c.a(requestValues2.a, requestValues2.b, requestValues2.c, new LoadDataCallback<EmailResponse>() { // from class: co.ujet.android.clean.domain.email.usecase.SendEmail.1
            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a(Object obj) {
                SendEmail.this.b.a(new ResponseValue((EmailResponse) obj));
            }

            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a() {
                SendEmail.this.b.onError();
            }
        });
    }
}
