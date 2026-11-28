package CheungHoiSHuen.comp2000.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import CheungHoiSHuen.comp2000.myapplication.databinding.FragmentApprovalFeedbackBinding;

public class ApprovalFeedbackFragment extends Fragment {

        private FragmentApprovalFeedbackBinding binding;

        @Override
        public View onCreateView(
                @NonNull LayoutInflater inflater, ViewGroup container,
                Bundle savedInstanceState
        ) {

            binding = FragmentApprovalFeedbackBinding.inflate(inflater, container, false);
            return binding.getRoot();

        }


        public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
            super.onViewCreated(view, savedInstanceState);

            binding.btnBackToApproval.setOnClickListener(v ->
                    NavHostFragment.findNavController(ApprovalFeedbackFragment.this)
                            .navigate(R.id.action_ApprovalFeedbackFragment_to_Approval2Fragment)
            );
        }

        @Override
        public void onDestroyView() {
            super.onDestroyView();
            binding = null;
        }
}
