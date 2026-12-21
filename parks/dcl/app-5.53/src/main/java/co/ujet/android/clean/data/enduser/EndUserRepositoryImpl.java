package co.ujet.android.clean.data.enduser;

import android.content.Context;
import android.content.SharedPreferences;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.enduser.EndUserRepository;
import co.ujet.android.clean.entity.enduser.EndUser;
import co.ujet.android.commons.libs.uson.Serializer;
import co.ujet.android.commons.libs.uson.Uson;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class EndUserRepositoryImpl implements EndUserRepository {
    public static EndUserRepositoryImpl c;
    public final SharedPreferences a;
    public final Serializer b;

    public EndUserRepositoryImpl(Context context, Uson uson) {
        this.a = context.getSharedPreferences("co.ujet.android.data.end_user", 0);
        this.b = uson;
    }

    @Override // co.ujet.android.clean.domain.enduser.EndUserRepository
    public final void a(LoadDataCallback loadDataCallback) {
        EndUser endUser = (EndUser) this.b.deserialize(this.a.getString("end_user", null), EndUser.class);
        if (endUser != null) {
            loadDataCallback.a(endUser);
        } else {
            loadDataCallback.a();
        }
    }

    @Override // co.ujet.android.clean.domain.enduser.EndUserRepository
    public final void b(LoadDataCallback loadDataCallback) {
        String string = this.a.getString("lang", null);
        if (string != null) {
            loadDataCallback.a(string);
        } else {
            loadDataCallback.a();
        }
    }

    @Override // co.ujet.android.clean.domain.enduser.EndUserRepository
    public final void a(EndUser endUser) {
        this.a.edit().putString("end_user", this.b.serialize(endUser, EndUser.class)).apply();
    }

    @Override // co.ujet.android.clean.domain.enduser.EndUserRepository
    public final void a(String str) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        (str == null ? editorEdit.remove("lang") : editorEdit.putString("lang", str)).apply();
    }
}
