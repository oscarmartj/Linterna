package es.upm.etsiinf.dam.linterna;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;

public class BootReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (!Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            return;
        }
        Intent serviceIntent = new Intent(context, TorchService.class);
        // Since Android 8 (minSdk 26) a background app cannot call startService();
        // TorchService calls startForeground() in onCreate(), as required.
        ContextCompat.startForegroundService(context, serviceIntent);
    }
}

