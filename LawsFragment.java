import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.Arrays;
import java.util.List;

public class LawsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_laws, container, false);
        TextView lawsTextView = view.findViewById(R.id.lawsTextView);

        List<String> laws = Arrays.asList(
                "1. Animal Welfare Act: Protects animals from cruelty.",
                "2. Prevention of Cruelty to Animals Act: Prohibits animal abuse.",
                "3. Wildlife Protection Act: Ensures the safety of endangered species."
        );

        StringBuilder lawsText = new StringBuilder();
        for (String law : laws) {
            lawsText.append(law).append("\n\n");
        }

        lawsTextView.setText(lawsText.toString());
        return view;
    }
}
