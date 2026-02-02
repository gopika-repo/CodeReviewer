package com.codereviewer.dao;

import com.codereviewer.dto.CodeReview;
import java.util.List;

public interface CodeReviewDAO {
    boolean addReview(CodeReview review);
    CodeReview getReviewById(int id);
    List<CodeReview> getAllReviews();
    List<CodeReview> getReviewsBySubmissionId(int submissionId);
    boolean deleteReview(int id);
}
