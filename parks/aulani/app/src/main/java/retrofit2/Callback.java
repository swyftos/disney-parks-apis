package retrofit2;

/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public interface Callback<T> {
    void onFailure(Call<T> call, Throwable th);

    void onResponse(Call<T> call, Response<T> response);
}
