package YU;

import com.akamai.botman.CYFMonitor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class Un {
    private static final FCN ASkEYG = new Un();

    /* JADX INFO: Incorrect field signature: LGGP; */
    private float UBlKVF;
    private int VDqOph;
    private Fi hAzudW;
    private String veGMOh = "";

    class Al implements Um.Fn {
        Al() {
        }

        @Override // YU.Um.Fn
        public void onCCACancel() {
            Un.access$300(Un.this);
            throw null;
        }

        @Override // YU.Um.Fn
        public void onCCAFailure(String str) {
            Un.access$300(Un.this);
            throw null;
        }

        @Override // YU.Um.Fn
        public void onCCAProgress(float f) {
            Un.this.UBlKVF = f;
            Un.this.hAzudW.updateCountdown(Un.this.UBlKVF);
        }

        @Override // YU.Um.Fn
        public void onCCASuccess() {
            Un.access$300(Un.this);
            throw null;
        }

        @Override // YU.Um.Fn
        public void onFinish() {
            if (Un.this.VDqOph == 0) {
                return;
            }
            Un.this.hAzudW.onFinished();
            synchronized (this) {
                Un.this.VDqOph = 0;
                Un.this.UBlKVF = 0.0f;
            }
        }
    }

    public interface Fi {
        void onFinished();

        void updateCountdown(float f);
    }

    static /* synthetic */ CYFMonitor.ChallengeActionCallback access$300(Un un) {
        un.getClass();
        return null;
    }

    public static Un getInstance() {
        return ASkEYG;
    }

    private void winCpV() {
        Um.getInstance().computeChallengeAction(new Al(), this.veGMOh);
        this.hAzudW.updateCountdown(this.UBlKVF);
    }

    public void ccaCancel() {
        Um.getInstance().stopCryptoChallenge();
    }

    public void setCCAPresenterCallback(Fi fi) {
        this.hAzudW = fi;
        winCpV();
    }
}
