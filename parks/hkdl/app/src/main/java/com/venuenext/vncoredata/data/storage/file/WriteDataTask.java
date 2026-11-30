package com.venuenext.vncoredata.data.storage.file;

import android.os.AsyncTask;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.venuenext.vncoredata.data.Environments;
import com.venuenext.vncoredata.utils.VenueNextLog;
import com.venuenext.vnfmdata.data.Order;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Instrumented
public class WriteDataTask extends AsyncTask implements TraceFieldInterface {
    public Trace _nr_trace;
    private FileStorage fileStorage;

    /* JADX INFO: renamed from: com.venuenext.vncoredata.data.storage.file.WriteDataTask$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType;

        static {
            int[] iArr = new int[FileStorage.DataType.values().length];
            $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType = iArr;
            try {
                iArr[FileStorage.DataType.ENVIRONMENTS_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.ENVIRONMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.VENUES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.PERSONAS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.USER_OAUTH_TOKEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.USER_OAUTH_TOKEN_SECRET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.USER_UUID.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.EXTERNAL_SECRET_ID.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.USER_EXTERNAL_TOKEN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.USER_CREDIT_CARD.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.USER_PROFILE_INFO.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.MERIDIAN_MAPS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.UI_CONFIG.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.GAME_EVENTS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.TICKETS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.TICKETS_ORDERS.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.PARKING_LOTS.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.ORDERS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.LOYALTY_DATA.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.LOYALTY_POINTS.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.MAGIC_MONEY.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.LIVESAFE_TIPS.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[FileStorage.DataType.SETTINGS.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
        }
    }

    public WriteDataTask(FileStorage fileStorage) {
        this.fileStorage = fileStorage;
    }

    private void writeData(String str, Object obj) throws Throwable {
        if (obj == null) {
            this.fileStorage.remove(str);
            return;
        }
        OutputStream outputStreamOpenOutputStream = this.fileStorage.openOutputStream(str);
        if (outputStreamOpenOutputStream == null) {
            return;
        }
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(outputStreamOpenOutputStream);
                try {
                    objectOutputStream2.writeObject(obj);
                    objectOutputStream2.close();
                } catch (Exception e) {
                    e = e;
                    objectOutputStream = objectOutputStream2;
                    this.fileStorage.notifyListeners("onCaughtException", e);
                    VenueNextLog.i(this, "Write data exception:" + str);
                    if (objectOutputStream != null) {
                        objectOutputStream.close();
                    } else {
                        outputStreamOpenOutputStream.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream = objectOutputStream2;
                    try {
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                        } else {
                            outputStreamOpenOutputStream.close();
                        }
                    } catch (IOException e2) {
                        this.fileStorage.notifyListeners("onCaughtException", e2);
                        e2.printStackTrace();
                    }
                    throw th;
                }
            } catch (IOException e3) {
                this.fileStorage.notifyListeners("onCaughtException", e3);
                e3.printStackTrace();
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    private void writeString(String str, String str2) throws Throwable {
        if (str2 == null) {
            this.fileStorage.remove(str);
            return;
        }
        OutputStream outputStreamOpenOutputStream = this.fileStorage.openOutputStream(str);
        if (outputStreamOpenOutputStream == null) {
            return;
        }
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(outputStreamOpenOutputStream);
                try {
                    objectOutputStream2.writeUTF(str2);
                    objectOutputStream2.close();
                } catch (Exception e) {
                    e = e;
                    objectOutputStream = objectOutputStream2;
                    this.fileStorage.notifyListeners("onCaughtException", e);
                    VenueNextLog.i(this, "Write String exception:" + str);
                    if (objectOutputStream != null) {
                        objectOutputStream.close();
                    } else {
                        outputStreamOpenOutputStream.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream = objectOutputStream2;
                    try {
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                        } else {
                            outputStreamOpenOutputStream.close();
                        }
                    } catch (IOException e2) {
                        this.fileStorage.notifyListeners("onCaughtException", e2);
                        e2.printStackTrace();
                    }
                    throw th;
                }
            } catch (IOException e3) {
                this.fileStorage.notifyListeners("onCaughtException", e3);
                e3.printStackTrace();
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) throws Throwable {
        try {
            TraceMachine.enterMethod(this._nr_trace, "WriteDataTask#doInBackground", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "WriteDataTask#doInBackground", (ArrayList) null);
        }
        Void voidDoInBackground = doInBackground(objArr);
        TraceMachine.exitMethod();
        return voidDoInBackground;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.AsyncTask
    protected Void doInBackground(Object... objArr) throws Throwable {
        FileStorage.DataType dataType = (FileStorage.DataType) objArr[0];
        Object obj = objArr[1];
        String str = objArr.length > 2 ? (String) objArr[2] : null;
        switch (AnonymousClass1.$SwitchMap$com$venuenext$vncoredata$data$storage$file$FileStorage$DataType[dataType.ordinal()]) {
            case 1:
                writeData("environments_list.json", (String) obj);
                return null;
            case 2:
                writeData("environment_v2.cer", (Environments.Environment) obj);
                return null;
            case 3:
                writeData("venues.json", obj);
                return null;
            case 4:
                writeData("personas.json", obj);
                return null;
            case 5:
                Settings.getInstance().setUserToken((obj == null || !(obj instanceof String)) ? null : (String) obj);
                return null;
            case 6:
                Settings.getInstance().setUserSecret((obj == null || !(obj instanceof String)) ? null : (String) obj);
                return null;
            case 7:
                Settings.getInstance().setUserUUID((obj == null || !(obj instanceof String)) ? null : (String) obj);
                return null;
            case 8:
                Settings.getInstance().setExternalSecretId((obj == null || !(obj instanceof String)) ? null : (String) obj);
                return null;
            case Order.State.DeliveryFailed /* 9 */:
                Settings.getInstance().setExternalUserToken((obj == null || !(obj instanceof String)) ? null : (String) obj);
                return null;
            case Order.State.SubmissionFailed /* 10 */:
                writeData("user_credit_card.json", obj);
                return null;
            case Order.State.PaymentFailed /* 11 */:
                writeData("user_profile_info.json", obj);
                return null;
            case Order.State.OrderCancelled /* 12 */:
                writeData("meridian_maps.json", obj);
                return null;
            case Order.State.ProblemReported /* 13 */:
                writeData(str, obj);
                return null;
            case Order.State.DeliveredWithoutAlcohol /* 14 */:
                writeData("game_events.json", obj);
                return null;
            case Order.State.ClosedWithoutAlcohol /* 15 */:
                writeData("tickets.json", obj);
                return null;
            case Order.State.PickupFailed /* 16 */:
                writeData("tickets_orders.json", obj);
                return null;
            case Order.State.REFUNDED /* 17 */:
                writeData("parking_lots.json", obj);
                return null;
            case Order.State.PARTIALLY_REFUNDED /* 18 */:
                writeData("orders.json", obj);
                return null;
            case Order.State.REFUND_FAILED /* 19 */:
                writeData("loyalty_data.json", obj);
                return null;
            case Order.State.SETTLEMENT_FAILED /* 20 */:
                writeData("loyalty_points.json", obj);
                return null;
            case 21:
                writeData("magic_money.json", obj);
                return null;
            case 22:
                writeData("livesafe_tips.json", obj);
                return null;
            case 23:
                writeString("settings.json", (obj == null || !(obj instanceof String)) ? null : (String) obj);
                return null;
            default:
                return null;
        }
    }
}
