package ng.kopkad.runns.agent;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.getcapacitor.BridgeActivity;

/**
 * Runns Agent: the agent web app (runns.kopkad.ng/agent) in an Android shell. The only native
 * part is background location during an order (the background-geolocation plugin), which
 * shows a "Runns · on a delivery" notification while it runs.
 */
public class MainActivity extends BridgeActivity {
    private static final int ASK_NOTIFICATIONS = 1;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Android 13+: the delivery notification needs this permission to show. Asked once,
        // up front, so it doesn't interrupt the first order.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                && ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                        != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.POST_NOTIFICATIONS}, ASK_NOTIFICATIONS);
        }
    }
}
